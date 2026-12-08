package com.example.access

import android.os.SystemClock

/**
 * Atomic in-memory access snapshot owned by the main application process.
 * Queried over IPC by the isolated :telegram process via TelegramBridgeProvider
 * so :telegram never opens a competing Firestore persistence instance.
 */
object MainProcessAccessState {

    private data class Snapshot(
        val isAdmin: Boolean,
        val expiresAtServerSeconds: Long,
        val anchorServerSeconds: Long,
        val anchorElapsedSeconds: Long
    )

    @Volatile
    private var snapshot: Snapshot? = null

    fun markUnlocked(state: AccessGateState.Unlocked) {
        val nowElapsed = SystemClock.elapsedRealtime() / 1000L
        val estimatedServerNow = if (state.isAdmin || state.expiresAtServerSeconds == Long.MAX_VALUE) {
            0L
        } else {
            (state.expiresAtServerSeconds - state.remainingSeconds).coerceAtLeast(0L)
        }
        snapshot = Snapshot(
            isAdmin = state.isAdmin,
            expiresAtServerSeconds = state.expiresAtServerSeconds,
            anchorServerSeconds = estimatedServerNow,
            anchorElapsedSeconds = nowElapsed
        )
    }

    fun clear() {
        snapshot = null
    }

    fun isCurrentlyUnlocked(): Boolean {
        val current = snapshot ?: return false
        if (current.isAdmin || current.expiresAtServerSeconds == Long.MAX_VALUE) return true
        val elapsedDelta = ((SystemClock.elapsedRealtime() / 1000L) - current.anchorElapsedSeconds).coerceAtLeast(0L)
        val estimatedServerNow = current.anchorServerSeconds + elapsedDelta
        return estimatedServerNow < current.expiresAtServerSeconds
    }
}
