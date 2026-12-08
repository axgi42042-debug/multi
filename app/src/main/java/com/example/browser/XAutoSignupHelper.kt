package com.example.browser

object XAutoSignupHelper {

    fun isXUrl(url: String?): Boolean {
        if (url.isNullOrBlank()) return false
        val low = url.lowercase()
        return low.contains("x.com") || low.contains("twitter.com")
    }

    fun buildToggleFlagScript(enabled: Boolean): String {
        return """
            (function() {
              try {
                window.__blastXAutoEnabled = Boolean($enabled);
                if ($enabled && typeof window.__blastXRunAutoStep === 'function') {
                  window.__blastXRunAutoStep();
                }
              } catch (_) {}
            })();
        """.trimIndent()
    }

    fun buildInstallScript(enabled: Boolean): String {
        return """
            (function() {
              try {
                window.__blastXAutoEnabled = Boolean($enabled);
                if (window.__blastXAutoInstalled) {
                  if ($enabled && typeof window.__blastXRunAutoStep === 'function') {
                    window.__blastXRunAutoStep();
                  }
                  return;
                }
                window.__blastXAutoInstalled = true;

                const BD_NAMES = [
                  "Tahmid Hasan", "Nusrat Jahan", "Tanvir Ahmed", "Farhana Akter",
                  "Rafiqul Islam", "Sadia Afrin", "Mehedi Hasan", "Tasnim Tabassum",
                  "Shakib Mahmud", "Mim Akter", "Rashedul Karim", "Sumaiya Rahman",
                  "Naimur Rahman", "Jannatul Ferdous", "Ariful Islam", "Mahmudul Hasan",
                  "Nadia Sultana", "Sabbir Hossain", "Lamia Islam", "Asifur Rahman",
                  "Fariha Tasnim", "Tariqul Islam", "Tanjila Khatun", "Kamrul Hasan",
                  "Sharmin Sultana", "Hasibul Islam", "Maliha Chowdhury", "Mushfiqur Rahman",
                  "Afia Anjum", "Shakil Ahmed", "Raisa Tabassum", "Imran Hossain",
                  "Nishat Tasnim", "Ashraful Alam", "Samira Khan", "Fahim Chowdhury",
                  "Tania Akter", "Rakibul Hasan", "Mehzabin Chowdhury", "Sohel Rana",
                  "Sabina Yasmin", "Jubayer Ahmed", "Nafisa Rahman", "Habibur Rahman",
                  "Ayesha Siddika", "Touhidul Islam", "Rima Akter", "Zahid Hasan",
                  "Monira Begum", "Saiful Islam", "Tahmina Akter", "Mahfuzur Rahman"
                ];

                const MONTHS = [
                  "January", "February", "March", "April", "May", "June",
                  "July", "August", "September", "October", "November", "December"
                ];

                let activeCycleId = -1;
                let pickedFullName = '';
                let pickedDob = null;
                let emailFilledAt = 0;
                let emailContinueClickedAt = 0;
                let emailContinueSawLoading = false;
                let emailContinueSettledAt = 0;
                let emailContinueBtnRef = null;
                let signupOtpReqAt = 0;
                let signupOtpFilledAt = 0;
                let dobSubmittedAt = 0;
                let lastDobFieldChangedAt = 0;
                let accountFilledAt = 0;
                let privacyClickedAt = 0;
                let postPrivacyNewPageAt = 0;
                let cloudflareTurnstileSeenAt = 0;
                let accountCreatedReported = false;
                let completedReported = false;
                let humanReported = false;
                let lastCreateAccClickAt = 0;
                let lastRetryClickAt = 0;

                let currentScreenTag = '';
                let screenEnteredAt = 0;
                let screenDwellMs = 0;
                let humanActionBusyUntil = 0;
                let typingActive = false;
                let typingGeneration = 0;
                let lastTypingFinishedAt = 0;
                let scheduledTimer = null;

                function randInt(min, max) {
                  return Math.floor(min + Math.random() * (max - min + 1));
                }

                function resetCycleState(newCid) {
                  activeCycleId = newCid;
                  pickedFullName = BD_NAMES[Math.floor(Math.random() * BD_NAMES.length)];
                  const now = new Date();
                  const age = 21 + Math.floor(Math.random() * 17);
                  const year = now.getFullYear() - age;
                  const month = 1 + Math.floor(Math.random() * 12);
                  const day = 1 + Math.floor(Math.random() * 28);
                  pickedDob = { year, month, day };
                  emailFilledAt = 0;
                  emailContinueClickedAt = 0;
                  emailContinueSawLoading = false;
                  emailContinueSettledAt = 0;
                  emailContinueBtnRef = null;
                  signupOtpReqAt = 0;
                  signupOtpFilledAt = 0;
                  dobSubmittedAt = 0;
                  lastDobFieldChangedAt = 0;
                  accountFilledAt = 0;
                  privacyClickedAt = 0;
                  postPrivacyNewPageAt = 0;
                  cloudflareTurnstileSeenAt = 0;
                  accountCreatedReported = false;
                  completedReported = false;
                  humanReported = false;
                  lastCreateAccClickAt = 0;
                  lastRetryClickAt = 0;
                  currentScreenTag = '';
                  screenEnteredAt = 0;
                  screenDwellMs = 0;
                  humanActionBusyUntil = 0;
                  typingActive = false;
                  typingGeneration++;
                  lastTypingFinishedAt = 0;
                  window.__blastXBrowserDone = false;
                  try { sessionStorage.removeItem('__blastXBrowserDone'); } catch (_) {}
                }

                function ensureScreenDwell(tag, minMs = 680, maxMs = 1220) {
                  const now = Date.now();
                  if (currentScreenTag !== tag) {
                    currentScreenTag = tag;
                    screenEnteredAt = now;
                    screenDwellMs = randInt(minMs, maxMs);
                    return false;
                  }
                  return (now - screenEnteredAt) >= screenDwellMs;
                }

                function scheduleStep(delayMs) {
                  if (!window.__blastXAutoEnabled) return;
                  if (scheduledTimer !== null) return;
                  const wait = Math.max(120, delayMs || randInt(540, 780));
                  scheduledTimer = setTimeout(() => {
                    scheduledTimer = null;
                    if (window.__blastXAutoEnabled && typeof window.__blastXRunAutoStep === 'function') {
                      window.__blastXRunAutoStep();
                    }
                  }, wait);
                }

                function reportXAccountCreatedOnce(cid) {
                  if (accountCreatedReported || !cid || cid <= 0) return;
                  try {
                    if (sessionStorage.getItem('__blastXAccCreated_' + cid) === '1') {
                      accountCreatedReported = true;
                      return;
                    }
                  } catch (_) {}
                  accountCreatedReported = true;
                  try { sessionStorage.setItem('__blastXAccCreated_' + cid, '1'); } catch (_) {}
                  try {
                    if (window.BlastAutoBridge && typeof window.BlastAutoBridge.onXAccountCreated === 'function') {
                      window.BlastAutoBridge.onXAccountCreated(cid);
                    }
                  } catch (_) {}
                }

                function markPrivacyClicked(cid) {
                  privacyClickedAt = Date.now();
                  try {
                    if (cid > 0) sessionStorage.setItem('__blastXPriv_' + cid, String(privacyClickedAt));
                  } catch (_) {}
                  try {
                    if (window.BlastAutoBridge && typeof window.BlastAutoBridge.markXPrivacyClicked === 'function') {
                      window.BlastAutoBridge.markXPrivacyClicked(cid);
                    }
                  } catch (_) {}
                }

                function getPrivacyClickedAt(cid) {
                  if (privacyClickedAt > 0) return privacyClickedAt;
                  try {
                    if (cid > 0) {
                      const v = parseInt(sessionStorage.getItem('__blastXPriv_' + cid) || '0', 10);
                      if (v > 0) {
                        privacyClickedAt = v;
                        return v;
                      }
                    }
                  } catch (_) {}
                  try {
                    if (cid > 0 && window.BlastAutoBridge && typeof window.BlastAutoBridge.isXPrivacyClicked === 'function') {
                      if (window.BlastAutoBridge.isXPrivacyClicked(cid)) {
                        privacyClickedAt = Date.now() - 1500;
                        return privacyClickedAt;
                      }
                    }
                  } catch (_) {}
                  return 0;
                }

                function readState() {
                  try {
                    if (window.BlastAutoBridge && typeof window.BlastAutoBridge.getXStateJson === 'function') {
                      const raw = window.BlastAutoBridge.getXStateJson();
                      if (raw) return JSON.parse(raw);
                    }
                  } catch (_) {}
                  return { xAutoEnabled: false };
                }

                function isVisible(el) {
                  if (!el || !el.isConnected) return false;
                  try {
                    let cur = el;
                    while (cur && cur !== document.body && cur !== document.documentElement) {
                      if (cur.hasAttribute('hidden') || cur.hasAttribute('inert')) return false;
                      if (cur.getAttribute('aria-hidden') === 'true') return false;
                      const st = window.getComputedStyle(cur);
                      if (st.display === 'none' || st.visibility === 'hidden' || parseFloat(st.opacity) === 0) return false;
                      cur = cur.parentElement;
                    }
                    const r = el.getBoundingClientRect();
                    return r.width >= 4 && r.height >= 4 && r.right > 0 && r.left < (window.innerWidth || 500);
                  } catch (_) {
                    return false;
                  }
                }

                function isDisabled(el) {
                  if (!el) return true;
                  try {
                    if (el.disabled === true || el.hasAttribute('disabled')) return true;
                    if (el.getAttribute('aria-disabled') === 'true') return true;
                    if (el.closest('[aria-disabled="true"]')) return true;
                    const st = window.getComputedStyle(el);
                    if (st.pointerEvents === 'none') return true;
                    if (parseFloat(st.opacity) < 0.65) return true;
                    const bg = st.backgroundColor || '';
                    if (bg.includes('0.5)') && el.getAttribute('role') === 'button') return true;
                  } catch (_) {}
                  return false;
                }

                function getBtnText(el) {
                  return (el ? (el.innerText || el.textContent || el.getAttribute('aria-label') || '') : '')
                    .replace(/\s+/g, ' ')
                    .trim();
                }

                function hasAnimatedSpinner(root) {
                  if (!root || !isVisible(root)) return false;
                  try {
                    if (root.matches && root.matches('[role="progressbar"], [aria-busy="true"]')) return true;
                    if (root.querySelector && root.querySelector('[role="progressbar"], [aria-busy="true"]')) return true;
                    const allNodes = [root, ...(root.querySelectorAll ? root.querySelectorAll('*') : [])];
                    for (const node of allNodes) {
                      if (!isVisible(node)) continue;
                      const tag = (node.tagName || '').toLowerCase();
                      if (tag === 'animate' || tag === 'animatetransform' || tag === 'animatemotion') return true;
                      const cs = window.getComputedStyle(node);
                      const animName = (cs.animationName || '').toLowerCase();
                      const animDur = parseFloat(cs.animationDuration || '0') || 0;
                      if (animName && animName !== 'none' && animDur > 0) return true;
                    }
                    const svgs = root.tagName && root.tagName.toLowerCase() === 'svg'
                      ? [root]
                      : [...(root.querySelectorAll ? root.querySelectorAll('svg') : [])];
                    for (const svg of svgs) {
                      if (!isVisible(svg)) continue;
                      const r = svg.getBoundingClientRect();
                      const btn = svg.closest && svg.closest('button, [role="button"]');
                      if (btn && r.width >= 10 && r.width <= 42 && r.height >= 10 && r.height <= 42) {
                        const btnTxt = getBtnText(btn);
                        if (!btnTxt || btnTxt.length <= 2) return true;
                      }
                    }
                  } catch (_) {}
                  return false;
                }

                function isEmailContinueStillLoading(elapsedAfterCont) {
                  try {
                    if (document.readyState && document.readyState !== 'complete') return true;
                    if ([...document.querySelectorAll('[role="progressbar"], [aria-busy="true"]')].some(isVisible)) {
                      return true;
                    }
                    if (emailContinueBtnRef && emailContinueBtnRef.isConnected && isVisible(emailContinueBtnRef)) {
                      if (hasAnimatedSpinner(emailContinueBtnRef)) return true;
                      if (elapsedAfterCont < 15000 && isDisabled(emailContinueBtnRef)) return true;
                    }
                    const btns = [...document.querySelectorAll('button, div[role="button"], span[role="button"], input[type="submit"]')];
                    for (const btn of btns) {
                      if (!isVisible(btn)) continue;
                      const txt = getBtnText(btn);
                      if (/^continue$|^next$/i.test(txt)) {
                        if (hasAnimatedSpinner(btn)) return true;
                        if (elapsedAfterCont < 15000 && isDisabled(btn)) return true;
                      } else if (!txt && hasAnimatedSpinner(btn)) {
                        const r = btn.getBoundingClientRect();
                        if (r.width >= 80 && r.height >= 28) return true;
                      }
                    }
                  } catch (_) {}
                  return false;
                }

                function checkEmailContinueWaitOrRetry(now, cid, lowText) {
                  const elapsedAfterCont = now - emailContinueClickedAt;
                  const continueBusy = isEmailContinueStillLoading(elapsedAfterCont);

                  if (continueBusy) {
                    emailContinueSawLoading = true;
                    emailContinueSettledAt = 0;
                    if (elapsedAfterCont < 25000) {
                      return;
                    }
                  }

                  if (!continueBusy && !emailContinueSawLoading && elapsedAfterCont < 700) {
                    return;
                  }

                  if (emailContinueSettledAt === 0) {
                    emailContinueSettledAt = now;
                  }

                  const settledElapsed = now - emailContinueSettledAt;
                  if (settledElapsed < 2000) {
                    return;
                  }

                  const hasOnboardSomethingWentWrong =
                    lowText.includes('something went wrong') &&
                    (lowText.includes('please try again') || lowText.includes('try again'));

                  if (!humanReported) {
                    humanReported = true;
                    const errReason = hasOnboardSomethingWentWrong
                      ? 'X onboarding error: Something went wrong'
                      : 'No new page after X email Continue';
                    if (window.BlastAutoBridge && typeof window.BlastAutoBridge.onXHumanVerificationOrError === 'function') {
                      window.BlastAutoBridge.onXHumanVerificationOrError(errReason, cid);
                    }
                  }
                }

                function setReactRawValue(el, val) {
                  if (!el) return false;
                  try {
                    const tag = (el.tagName || '').toUpperCase();
                    const proto = tag === 'SELECT'
                      ? HTMLSelectElement.prototype
                      : (tag === 'TEXTAREA' ? HTMLTextAreaElement.prototype : HTMLInputElement.prototype);
                    const desc = Object.getOwnPropertyDescriptor(proto, 'value');
                    if (el._valueTracker) {
                      el._valueTracker.setValue(val === '' ? '__blast_prev__' : '');
                    }
                    if (desc && desc.set) {
                      desc.set.call(el, val);
                    } else {
                      el.value = val;
                    }
                    try {
                      el.dispatchEvent(new InputEvent('input', { bubbles: true, cancelable: true, inputType: 'insertText', data: String(val) }));
                    } catch (_) {
                      el.dispatchEvent(new Event('input', { bubbles: true, cancelable: true }));
                    }
                    el.dispatchEvent(new Event('change', { bubbles: true, cancelable: true }));
                    return true;
                  } catch (_) {
                    return false;
                  }
                }

                function appendCharHuman(el, currentStr, ch) {
                  if (!el || !el.isConnected) return false;
                  try {
                    if (document.activeElement !== el) el.focus();
                  } catch (_) {}
                  try {
                    el.dispatchEvent(new KeyboardEvent('keydown', { key: ch, bubbles: true, cancelable: true }));
                  } catch (_) {}
                  try {
                    el.dispatchEvent(new KeyboardEvent('keypress', { key: ch, bubbles: true, cancelable: true }));
                  } catch (_) {}
                  const nextStr = currentStr + ch;
                  try {
                    const tag = (el.tagName || '').toUpperCase();
                    const proto = tag === 'TEXTAREA' ? HTMLTextAreaElement.prototype : HTMLInputElement.prototype;
                    const desc = Object.getOwnPropertyDescriptor(proto, 'value');
                    if (el._valueTracker) {
                      el._valueTracker.setValue(currentStr);
                    }
                    if (desc && desc.set) {
                      desc.set.call(el, nextStr);
                    } else {
                      el.value = nextStr;
                    }
                    try {
                      el.dispatchEvent(new InputEvent('input', { bubbles: true, cancelable: true, inputType: 'insertText', data: ch }));
                    } catch (_) {
                      el.dispatchEvent(new Event('input', { bubbles: true, cancelable: true }));
                    }
                  } catch (_) {
                    return false;
                  }
                  try {
                    el.dispatchEvent(new KeyboardEvent('keyup', { key: ch, bubbles: true, cancelable: true }));
                  } catch (_) {}
                  return true;
                }

                function humanTapElement(el, onTapped, allowScroll = true) {
                  if (!el || !el.isConnected || !isVisible(el)) return false;
                  try {
                    if (window.BlastAutoBridge &&
                      typeof window.BlastAutoBridge.isNativeTouchBusy === 'function' &&
                      window.BlastAutoBridge.isNativeTouchBusy()) {
                      return false;
                    }
                  } catch (_) {}
                  const r = el.getBoundingClientRect();
                  const vw = window.innerWidth || document.documentElement.clientWidth || 390;
                  const vh = window.innerHeight || document.documentElement.clientHeight || 844;
                  if (r.width < 4 || r.height < 4) return false;

                  if (allowScroll && (r.top < 28 || r.bottom > vh - 28 || r.left < 4 || r.right > vw - 4)) {
                    const scrollDown = r.bottom > vh - 28;
                    const startY = scrollDown ? vh * (0.64 + Math.random() * 0.08) : vh * (0.28 + Math.random() * 0.08);
                    const endY = scrollDown ? vh * (0.30 + Math.random() * 0.08) : vh * (0.64 + Math.random() * 0.08);
                    if (window.BlastAutoBridge && typeof window.BlastAutoBridge.performNativeHumanSwipeScroll === 'function') {
                      if (window.BlastAutoBridge.performNativeHumanSwipeScroll(startY, endY, vw)) {
                        humanActionBusyUntil = Date.now() + randInt(540, 760);
                        scheduleStep(randInt(560, 780));
                        return false;
                      }
                    }
                    try {
                      el.scrollIntoView({ block: 'center', behavior: 'smooth' });
                      humanActionBusyUntil = Date.now() + randInt(460, 640);
                      scheduleStep(randInt(480, 680));
                    } catch (_) {}
                    return false;
                  }

                  const rx = 0.34 + (Math.random() + Math.random()) * 0.16;
                  const ry = 0.36 + (Math.random() + Math.random()) * 0.14;
                  let cx = r.left + r.width * rx;
                  let cy = r.top + r.height * ry;
                  try {
                    const hit = document.elementFromPoint(cx, cy);
                    if (hit && hit !== el && !el.contains(hit) && !hit.contains(el)) {
                      cx = r.left + r.width * 0.5;
                      cy = r.top + r.height * 0.5;
                    }
                  } catch (_) {}

                  if (window.BlastAutoBridge && typeof window.BlastAutoBridge.performNativeTouchTap === 'function') {
                    const dispatched = window.BlastAutoBridge.performNativeTouchTap(cx, cy, vw);
                    if (!dispatched) {
                      return false;
                    }
                    humanActionBusyUntil = Date.now() + randInt(230, 350);
                    if (typeof onTapped === 'function') {
                      setTimeout(() => {
                        try { onTapped(); } catch (_) {}
                      }, randInt(135, 205));
                    }
                    return true;
                  }
                  return false;
                }

                function startHumanTapAndType(el, targetValue, cid, afterDoneDelayMin = 380, afterDoneDelayMax = 660, onDone) {
                  if (!el || !el.isConnected || typingActive) return false;
                  const gen = ++typingGeneration;
                  typingActive = true;
                  const str = String(targetValue || '');

                  const beginTyping = () => {
                    if (gen !== typingGeneration || !window.__blastXAutoEnabled || activeCycleId !== cid || !el.isConnected) {
                      typingActive = false;
                      return;
                    }
                    try { el.focus(); } catch (_) {}
                    const existing = (el.value || '');
                    if (existing && !str.startsWith(existing)) {
                      setReactRawValue(el, '');
                    }
                    let idx = ((el.value || '') && str.startsWith(el.value || '')) ? (el.value || '').length : 0;

                    function typeNextChar() {
                      if (gen !== typingGeneration || !window.__blastXAutoEnabled || activeCycleId !== cid || !el.isConnected) {
                        typingActive = false;
                        return;
                      }
                      if (idx >= str.length) {
                        try {
                          el.dispatchEvent(new Event('change', { bubbles: true, cancelable: true }));
                        } catch (_) {}
                        typingActive = false;
                        lastTypingFinishedAt = Date.now();
                        humanActionBusyUntil = Date.now() + randInt(260, 440);
                        if (typeof onDone === 'function') {
                          try { onDone(); } catch (_) {}
                        }
                        scheduleStep(randInt(afterDoneDelayMin, afterDoneDelayMax));
                        return;
                      }
                      const ch = str.charAt(idx);
                      const curVal = str.slice(0, idx);
                      appendCharHuman(el, curVal, ch);
                      idx++;
                      let nextDelay = randInt(42, 108);
                      if (ch === '@' || ch === '.' || /[A-Z0-9!#$%^&*]/.test(ch) && Math.random() < 0.25) {
                        nextDelay += randInt(45, 115);
                      }
                      setTimeout(typeNextChar, nextDelay);
                    }

                    setTimeout(typeNextChar, randInt(170, 320));
                  };

                  const tapped = humanTapElement(el, () => {
                    beginTyping();
                  }, true);
                  if (!tapped) {
                    typingActive = false;
                    return false;
                  }
                  return true;
                }

                function findClickableByRegex(regex, excludeRegex) {
                  const primary = [...document.querySelectorAll('button, a, div[role="button"], span[role="button"], [role="link"], div[tabindex="0"], span[tabindex="0"], label')];
                  let matches = primary.filter(el => {
                    if (!isVisible(el) || isDisabled(el)) return false;
                    const txt = getBtnText(el);
                    if (!txt || txt.length > 60) return false;
                    if (excludeRegex && excludeRegex.test(txt)) return false;
                    return regex.test(txt);
                  });
                  if (matches.length === 0) {
                    const fallback = [...document.querySelectorAll('span, div')];
                    matches = fallback.filter(el => {
                      if (!isVisible(el) || isDisabled(el)) return false;
                      if (el.children && el.children.length > 2) return false;
                      const txt = getBtnText(el);
                      if (!txt || txt.length > 40) return false;
                      if (excludeRegex && excludeRegex.test(txt)) return false;
                      return regex.test(txt);
                    });
                  }
                  if (matches.length === 0) return null;
                  matches.sort((a, b) => {
                    const aBtn = a.tagName === 'BUTTON' || a.getAttribute('role') === 'button' || a.tagName === 'A' ? 0 : 1;
                    const bBtn = b.tagName === 'BUTTON' || b.getAttribute('role') === 'button' || b.tagName === 'A' ? 0 : 1;
                    if (aBtn !== bBtn) return aBtn - bBtn;
                    return getBtnText(a).length - getBtnText(b).length;
                  });
                  return matches[0];
                }

                function describeInputContext(input) {
                  const parts = [
                    input.getAttribute('aria-label') || '',
                    input.getAttribute('placeholder') || '',
                    input.getAttribute('name') || '',
                    input.getAttribute('autocomplete') || '',
                    input.getAttribute('type') || ''
                  ];
                  if (input.id) {
                    const lbl = document.querySelector('label[for="' + CSS.escape(input.id) + '"]');
                    if (lbl) parts.push(getBtnText(lbl));
                  }
                  const parentLbl = input.closest('label');
                  if (parentLbl) parts.push(getBtnText(parentLbl));
                  const container = input.closest('div')?.parentElement;
                  if (container) {
                    const sibTexts = [...container.querySelectorAll('label, span, div')].slice(0, 6).map(x => getBtnText(x)).filter(t => t.length < 40);
                    parts.push(sibTexts.join(' '));
                  }
                  return parts.join(' ').toLowerCase();
                }

                function visibleInputs() {
                  return [...document.querySelectorAll('input:not([type="hidden"]):not([type="checkbox"]):not([type="radio"])')]
                    .filter(isVisible);
                }

                function visibleSelects() {
                  return [...document.querySelectorAll('select')].filter(isVisible);
                }

                function findInputMatching(matcherFn) {
                  return visibleInputs().find(inp => matcherFn(describeInputContext(inp), inp)) || null;
                }

                function findTargetSelectOption(selectEl, matchFn) {
                  if (!selectEl) return null;
                  const opts = [...selectEl.options];
                  return opts.find((opt, idx) => !opt.disabled && idx > 0 && matchFn(opt)) ||
                    opts.find(opt => !opt.disabled && opt.value && matchFn(opt)) ||
                    null;
                }

                function applyHumanSelectValue(selectEl, targetValue) {
                  if (!selectEl) return false;
                  try { selectEl.focus(); } catch (_) {}
                  try {
                    selectEl.dispatchEvent(new MouseEvent('mousedown', { bubbles: true, cancelable: true, view: window }));
                  } catch (_) {}
                  const ok = setReactRawValue(selectEl, targetValue);
                  try {
                    selectEl.dispatchEvent(new Event('blur', { bubbles: true }));
                  } catch (_) {}
                  return ok;
                }

                let stepRunning = false;
                window.__blastXRunAutoStep = function() {
                  if (!window.__blastXAutoEnabled || stepRunning || typingActive) return;
                  const nowPre = Date.now();
                  if (nowPre < humanActionBusyUntil) {
                    scheduleStep(humanActionBusyUntil - nowPre + 60);
                    return;
                  }
                  try {
                    if (window.BlastAutoBridge &&
                      typeof window.BlastAutoBridge.isNativeTouchBusy === 'function' &&
                      window.BlastAutoBridge.isNativeTouchBusy()) {
                      scheduleStep(180);
                      return;
                    }
                  } catch (_) {}

                  stepRunning = true;
                  try {
                    const st = readState();
                    if (!st || !st.xAutoEnabled || !st.xEmail) return;
                    if (st.xPhase === 'SEND_MMX_2FA_AND_COOKIES' || st.xPhase === 'WAIT_MMX_CREDS' || st.xPhase === 'WAIT_TAKSLY_EMAIL') {
                      return;
                    }
                    const cid = typeof st.xCycleId === 'number' ? st.xCycleId : 0;
                    if (cid !== activeCycleId) {
                      resetCycleState(cid);
                    }
                    try {
                      if (sessionStorage.getItem('__blastXBrowserDoneCycle') === String(cid)) {
                        window.__blastXBrowserDone = true;
                      }
                    } catch (_) {}
                    if (window.__blastXBrowserDone) return;

                    const now = Date.now();
                    const href = (window.location.href || '').toLowerCase();
                    const bodyText = (document.body ? (document.body.innerText || '') : '');
                    const lowText = bodyText.toLowerCase();

                    if (lowText.includes('something went wrong') && lowText.includes('try reloading')) {
                      if (ensureScreenDwell('RELOAD_ERROR', 700, 1200)) {
                        const retryBtn = findClickableByRegex(/^retry$|^reload$/i);
                        if (retryBtn && now - lastRetryClickAt > 2500) {
                          lastRetryClickAt = now;
                          humanTapElement(retryBtn);
                        }
                      }
                      return;
                    }

                    // Human verification / Arkose captcha / Confirm you're a human / stuck Cloudflare Turnstile
                    const vh = window.innerHeight || document.documentElement.clientHeight || 900;
                    let hasNonCfCaptchaIframe = false;
                    let hasCfChallengeIframe = false;
                    [...document.querySelectorAll('iframe')].forEach(f => {
                      if (!isVisible(f)) return;
                      const src = (f.getAttribute('src') || f.getAttribute('title') || '').toLowerCase();
                      const r = f.getBoundingClientRect();
                      if (src.includes('challenges.cloudflare')) {
                        if (r.width >= 80 && r.height >= 40 && r.bottom > 0 && r.top < vh) {
                          hasCfChallengeIframe = true;
                        }
                        return;
                      }
                      const isCaptchaVendor = src.includes('arkoselabs') || src.includes('funcaptcha') ||
                        src.includes('captcha') || src.includes('recaptcha') || src.includes('hcaptcha') ||
                        src.includes('challenge');
                      if (isCaptchaVendor && r.width >= 80 && r.height >= 80 && r.bottom > 0 && r.top < vh) {
                        hasNonCfCaptchaIframe = true;
                      }
                    });
                    const explicitHumanPrompt =
                      /(?:continue|confirm|verify|prove)[\s,]+you(?:'|’|\s+a)?re\s+(?:a\s+)?human/i.test(lowText) ||
                      lowText.includes("you're human") ||
                      lowText.includes('you’re human') ||
                      lowText.includes("you're a human") ||
                      lowText.includes('you’re a human') ||
                      lowText.includes('you are human') ||
                      lowText.includes('you are a human') ||
                      lowText.includes("confirm you're human") ||
                      lowText.includes('confirm you’re human') ||
                      lowText.includes('confirm you are human') ||
                      lowText.includes("confirm you're a human") ||
                      lowText.includes('confirm you’re a human') ||
                      lowText.includes('confirm you are a human') ||
                      lowText.includes("verify you're human") ||
                      lowText.includes('verify you’re human') ||
                      lowText.includes('verify you are human') ||
                      lowText.includes("prove you're human") ||
                      lowText.includes('prove you are human') ||
                      lowText.includes("verify that you're a real person") ||
                      lowText.includes('verify that you’re a real person') ||
                      lowText.includes('confirm with face') ||
                      lowText.includes('before signing into x, we need to verify') ||
                      lowText.includes('are you a robot') ||
                      lowText.includes('pass this challenge') ||
                      lowText.includes('authenticate your account') ||
                      (lowText.includes('start puzzle') && lowText.includes('verify'));

                    const isAccessChallengeUrl = href.includes('/account/access');
                    const isTurnstileScreen = isAccessChallengeUrl ||
                      lowText.includes('performing security verification') ||
                      lowText.includes('verify you are not a bot') ||
                      hasCfChallengeIframe;
                    if (isTurnstileScreen && !explicitHumanPrompt && !hasNonCfCaptchaIframe) {
                      if (cloudflareTurnstileSeenAt === 0) {
                        cloudflareTurnstileSeenAt = now;
                      }
                      const stuckExplicit = lowText.includes('stuck?') || lowText.includes('troubleshoot');
                      const cfTimeout = stuckExplicit ? 9000 : 18000;
                      if (now - cloudflareTurnstileSeenAt < cfTimeout) {
                        return;
                      }
                    } else {
                      cloudflareTurnstileSeenAt = 0;
                    }

                    const isHumanVerificationScreen = explicitHumanPrompt ||
                      hasNonCfCaptchaIframe ||
                      (isTurnstileScreen && cloudflareTurnstileSeenAt > 0 && (now - cloudflareTurnstileSeenAt >= (lowText.includes('stuck?') ? 9000 : 18000)));
                    if (isHumanVerificationScreen) {
                      if (!humanReported) {
                        humanReported = true;
                        if (window.BlastAutoBridge && typeof window.BlastAutoBridge.onXHumanVerificationOrError === 'function') {
                          window.BlastAutoBridge.onXHumanVerificationOrError("Confirm you're a human verification", cid);
                        }
                      }
                      return;
                    }

                    // 2a. Birthday screen ("When's your birthday?")
                    const selects = visibleSelects();
                    if (selects.length >= 3 || lowText.includes("when's your birthday") || lowText.includes("when’s your birthday")) {
                      if (!ensureScreenDwell('DOB', 750, 1280)) {
                        scheduleStep(620);
                        return;
                      }
                      if (selects.length >= 3 && pickedDob) {
                        let monthSel = null, daySel = null, yearSel = null;
                        selects.forEach(s => {
                          const ctx = describeInputContext(s);
                          if (ctx.includes('month')) monthSel = s;
                          else if (ctx.includes('day')) daySel = s;
                          else if (ctx.includes('year')) yearSel = s;
                        });
                        if (!monthSel || !daySel || !yearSel) {
                          monthSel = selects[0];
                          daySel = selects[1];
                          yearSel = selects[2];
                        }
                        if (now - lastDobFieldChangedAt < 430) {
                          scheduleStep(450);
                          return;
                        }
                        const monthName = MONTHS[pickedDob.month - 1].toLowerCase();
                        const monthOpt = findTargetSelectOption(monthSel, opt => {
                          const t = (opt.textContent || '').trim().toLowerCase();
                          const v = (opt.value || '').trim();
                          return t.startsWith(monthName.slice(0, 3)) || v === String(pickedDob.month) || v === String(pickedDob.month).padStart(2, '0');
                        });
                        if (monthOpt && monthSel.value !== monthOpt.value) {
                          applyHumanSelectValue(monthSel, monthOpt.value);
                          lastDobFieldChangedAt = now;
                          scheduleStep(randInt(440, 760));
                          return;
                        }
                        const dayOpt = findTargetSelectOption(daySel, opt => {
                          const t = (opt.textContent || '').trim();
                          const v = (opt.value || '').trim();
                          return t === String(pickedDob.day) || v === String(pickedDob.day) || v === String(pickedDob.day).padStart(2, '0');
                        });
                        if (dayOpt && daySel.value !== dayOpt.value) {
                          applyHumanSelectValue(daySel, dayOpt.value);
                          lastDobFieldChangedAt = now;
                          scheduleStep(randInt(440, 760));
                          return;
                        }
                        const yearOpt = findTargetSelectOption(yearSel, opt => {
                          const t = (opt.textContent || '').trim();
                          const v = (opt.value || '').trim();
                          return t === String(pickedDob.year) || v === String(pickedDob.year);
                        });
                        if (yearOpt && yearSel.value !== yearOpt.value) {
                          applyHumanSelectValue(yearSel, yearOpt.value);
                          lastDobFieldChangedAt = now;
                          scheduleStep(randInt(560, 920));
                          return;
                        }
                        const allDobReady =
                          (!monthOpt || monthSel.value === monthOpt.value) &&
                          (!dayOpt || daySel.value === dayOpt.value) &&
                          (!yearOpt || yearSel.value === yearOpt.value);
                        const contBtn = findClickableByRegex(/^continue$|^next$/i);
                        if (contBtn && allDobReady && now - lastDobFieldChangedAt >= 520 && now - dobSubmittedAt > 2000) {
                          dobSubmittedAt = now;
                          humanTapElement(contBtn);
                        }
                      }
                      return;
                    }

                    // 2b. "Set up your account" (Name, Username, Password)
                    const pwdInput = findInputMatching((ctx, inp) => inp.type === 'password' || ctx.includes('password'));
                    const userInput = findInputMatching((ctx, inp) => ctx.includes('username') && !ctx.includes('email'));
                    const nameInput = findInputMatching((ctx, inp) =>
                      (ctx.includes('full name') || (ctx.includes('name') && !ctx.includes('username') && !ctx.includes('email'))) &&
                      inp.type !== 'password'
                    );
                    if (lowText.includes('set up your account') || (pwdInput && (userInput || nameInput))) {
                      if (!ensureScreenDwell('ACCOUNT_SETUP', 720, 1200)) {
                        scheduleStep(620);
                        return;
                      }
                      if (nameInput && (nameInput.value || '').trim() !== pickedFullName) {
                        startHumanTapAndType(nameInput, pickedFullName, cid, 380, 640);
                        return;
                      }
                      if (userInput && st.xUsername && (userInput.value || '').trim().replace(/^@/, '') !== st.xUsername) {
                        startHumanTapAndType(userInput, st.xUsername, cid, 380, 640);
                        return;
                      }
                      if (pwdInput && st.xPassword && (pwdInput.value || '') !== st.xPassword) {
                        startHumanTapAndType(pwdInput, st.xPassword, cid, 480, 820);
                        return;
                      }
                      const nameReady = !nameInput || (nameInput.value || '').trim().length >= 2;
                      const userReady = !userInput || !st.xUsername || (userInput.value || '').trim().replace(/^@/, '') === st.xUsername;
                      const pwdReady = !pwdInput || !st.xPassword || (pwdInput.value || '') === st.xPassword;
                      const contBtn = findClickableByRegex(/^continue$|^next$|^sign up$/i);
                      if (contBtn && nameReady && userReady && pwdReady &&
                        now - lastTypingFinishedAt >= 480 &&
                        now - accountFilledAt > 2200) {
                        accountFilledAt = now;
                        humanTapElement(contBtn);
                      }
                      return;
                    }

                    // 2c. "Privacy preferences" -> Real human finger touch on Continue
                    if (lowText.includes('privacy preferences') ||
                      lowText.includes('choose your settings before finishing signup') ||
                      lowText.includes('customize your experience')) {
                      if (!ensureScreenDwell('PRIVACY_PREFS', 720, 1260)) {
                        scheduleStep(620);
                        return;
                      }
                      const contBtn = findClickableByRegex(/^continue$|^next$/i);
                      const lastPriv = getPrivacyClickedAt(cid);
                      if (contBtn && !hasAnimatedSpinner(contBtn) && (lastPriv === 0 || now - lastPriv > 4200)) {
                        humanTapElement(contBtn, () => {
                          markPrivacyClicked(cid);
                        });
                      }
                      return;
                    }

                    // 2d. Signup Email Verification Code ("We sent you a code")
                    const isSignupOtpScreen = lowText.includes('we sent you a code') ||
                      lowText.includes('enter it below to verify') ||
                      (lowText.includes('verification code') && !lowText.includes('email or username'));
                    if (isSignupOtpScreen) {
                      const codeInput = findInputMatching((ctx, inp) =>
                        ctx.includes('code') || ctx.includes('otp') || inp.type === 'tel' || inp.type === 'number' || inp.type === 'text'
                      );
                      if (codeInput) {
                        if (/^[0-9]{6}$/.test(st.xSignupOtp || '') && st.xSignupOtp !== st.xLastFilledSignupOtp) {
                          if (!ensureScreenDwell('SIGNUP_OTP', 500, 920)) {
                            scheduleStep(520);
                            return;
                          }
                          const otpToType = st.xSignupOtp;
                          startHumanTapAndType(codeInput, otpToType, cid, 550, 920, () => {
                            signupOtpFilledAt = Date.now();
                            if (window.BlastAutoBridge && typeof window.BlastAutoBridge.markXSignupOtpFilled === 'function') {
                              window.BlastAutoBridge.markXSignupOtpFilled(otpToType);
                            }
                          });
                          return;
                        }
                        if (st.xLastFilledSignupOtp &&
                          (codeInput.value || '').trim() === st.xLastFilledSignupOtp &&
                          now - lastTypingFinishedAt >= 520 &&
                          now - signupOtpFilledAt > 2000) {
                          const nextBtn = findClickableByRegex(/^continue$|^next$|^verify$/i);
                          if (nextBtn) {
                            signupOtpFilledAt = now;
                            humanTapElement(nextBtn);
                          }
                          return;
                        }
                        if (!st.xLastFilledSignupOtp && st.xPhase !== 'NEED_X_SIGNUP_OTP' && now - signupOtpReqAt > 3500) {
                          signupOtpReqAt = now;
                          if (window.BlastAutoBridge && typeof window.BlastAutoBridge.requestXSignupOtp === 'function') {
                            window.BlastAutoBridge.requestXSignupOtp();
                          }
                        }
                        return;
                      }
                    }

                    // 3. Post-Privacy Preferences -> Wait for new page to appear & settle, then capture cookies (NO X 2FA!)
                    const privAt = getPrivacyClickedAt(cid);
                    const stillOnOnboardingPrompt =
                      lowText.includes('privacy preferences') ||
                      lowText.includes('choose your settings before finishing signup') ||
                      lowText.includes('customize your experience') ||
                      lowText.includes('set up your account') ||
                      lowText.includes("when's your birthday") ||
                      lowText.includes('when’s your birthday') ||
                      lowText.includes('we sent you a code');
                    const hasBusyOverlay = [...document.querySelectorAll('[role="progressbar"], [aria-busy="true"]')].some(isVisible);
                    const hasTransitionedAfterPrivacy =
                      !stillOnOnboardingPrompt &&
                      (privAt > 0 ||
                        href.includes('/home') ||
                        (!href.includes('onboard') && !href.includes('login') && accountFilledAt > 0 && now - accountFilledAt > 4000));

                    if (hasTransitionedAfterPrivacy) {
                      if (privAt > 0 && now - privAt < 900) {
                        scheduleStep(450);
                        return;
                      }
                      if (document.readyState !== 'complete' || hasBusyOverlay || bodyText.trim().length < 15) {
                        postPrivacyNewPageAt = 0;
                        scheduleStep(450);
                        return;
                      }
                      if (postPrivacyNewPageAt === 0) {
                        postPrivacyNewPageAt = now;
                        scheduleStep(950);
                        return;
                      }
                      if (now - postPrivacyNewPageAt < 900) {
                        scheduleStep(950 - (now - postPrivacyNewPageAt));
                        return;
                      }
                      if (!completedReported) {
                        completedReported = true;
                        window.__blastXBrowserDone = true;
                        try { sessionStorage.setItem('__blastXBrowserDoneCycle', String(cid)); } catch (_) {}
                        if (window.BlastAutoBridge && typeof window.BlastAutoBridge.onX2faDoneAndCaptureCookies === 'function') {
                          window.BlastAutoBridge.onX2faDoneAndCaptureCookies(cid);
                        }
                      }
                      return;
                    } else {
                      postPrivacyNewPageAt = 0;
                    }

                    // 2e. "See what's happening" / Email input screen
                    if (emailContinueClickedAt === 0) {
                      try {
                        const savedContAt = parseInt(sessionStorage.getItem('__blastXEmailContAt_' + cid) || '0', 10);
                        if (savedContAt > 0) emailContinueClickedAt = savedContAt;
                      } catch (_) {}
                    }

                    const emailInput = findInputMatching((ctx, inp) =>
                      inp.type === 'email' ||
                      ctx.includes('email or username') ||
                      (ctx.includes('email') && !ctx.includes('code'))
                    );
                    if (emailInput && (lowText.includes("see what's happening") || lowText.includes("see what’s happening") || !lowText.includes('sign in to x'))) {
                      if (emailContinueClickedAt === 0) {
                        if (!ensureScreenDwell('EMAIL', 680, 1180)) {
                          scheduleStep(620);
                          return;
                        }
                        if ((emailInput.value || '').trim() !== st.xEmail && now - emailFilledAt > 700) {
                          emailFilledAt = now;
                          startHumanTapAndType(emailInput, st.xEmail, cid, 450, 760);
                          return;
                        }

                        const isLoadingSpinner = [...document.querySelectorAll('[role="progressbar"], [aria-busy="true"]')].some(isVisible);
                        if (isLoadingSpinner) {
                          return;
                        }

                        const contBtn = findClickableByRegex(/^continue$|^next$/i);
                        if (contBtn &&
                          (emailInput.value || '').trim() === st.xEmail &&
                          now - lastTypingFinishedAt >= 480 &&
                          now - emailFilledAt > 400) {
                          humanTapElement(contBtn, () => {
                            const clickedNow = Date.now();
                            emailContinueClickedAt = clickedNow;
                            emailContinueSawLoading = false;
                            emailContinueSettledAt = 0;
                            emailContinueBtnRef = contBtn;
                            try { sessionStorage.setItem('__blastXEmailContAt_' + cid, String(clickedNow)); } catch (_) {}
                          });
                        }
                        return;
                      }

                      // Continue was already clicked: let Continue button finish loading completely,
                      // then wait 2s after it becomes steady before retrying in a new browser.
                      checkEmailContinueWaitOrRetry(now, cid, lowText);
                      return;
                    }

                    // If Continue was clicked once and emailInput disappeared (e.g. loading overlay) without reaching a new step
                    if (emailContinueClickedAt > 0 &&
                      dobSubmittedAt === 0 &&
                      accountFilledAt === 0 &&
                      privacyClickedAt === 0 &&
                      signupOtpReqAt === 0 &&
                      signupOtpFilledAt === 0 &&
                      postPrivacyNewPageAt === 0) {
                      checkEmailContinueWaitOrRetry(now, cid, lowText);
                      return;
                    }

                    // 2f. If landed on "Sign in to X" first, click "Sign up" or "Create account"
                    if ((lowText.includes('sign in to x') || lowText.includes('happening now')) && !emailInput && !pwdInput) {
                      if (!ensureScreenDwell('SIGNIN_LANDING', 700, 1250)) {
                        scheduleStep(620);
                        return;
                      }
                      const signUpLink = findClickableByRegex(/^sign\s*up$|^create\s*account$/i);
                      if (signUpLink && now - lastCreateAccClickAt > 2500) {
                        lastCreateAccClickAt = now;
                        humanTapElement(signUpLink);
                        return;
                      }
                    }
                  } finally {
                    stepRunning = false;
                  }
                };

                if (!window.__blastXObserverInstalled) {
                  window.__blastXObserverInstalled = true;
                  try {
                    const obs = new MutationObserver(() => {
                      if (window.__blastXAutoEnabled) {
                        scheduleStep(randInt(240, 390));
                      }
                    });
                    if (document.documentElement) {
                      obs.observe(document.documentElement, { childList: true, subtree: true, attributes: true });
                    }
                  } catch (_) {}
                  (function runJitteredPoll() {
                    setTimeout(() => {
                      try {
                        if (window.__blastXAutoEnabled && typeof window.__blastXRunAutoStep === 'function') {
                          window.__blastXRunAutoStep();
                        }
                      } catch (_) {}
                      runJitteredPoll();
                    }, randInt(520, 780));
                  })();
                }

                if (window.__blastXAutoEnabled) {
                  scheduleStep(randInt(420, 680));
                }
              } catch (_) {}
            })();
        """.trimIndent()
    }
}
