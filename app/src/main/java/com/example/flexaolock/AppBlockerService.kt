package com.example.flexaolock

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.view.accessibility.AccessibilityEvent

class AppBlockerService : AccessibilityService() {

    private var lastUnlockedPackage: String? = null
    private var unlockUntil: Long = 0L

    private val ignoredPackages = setOf(
        "com.example.flexaolock",
        "com.android.systemui",
        "com.android.settings",
        "com.google.android.inputmethod.latin"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val pkg = event.packageName?.toString() ?: return

        if (ignoredPackages.contains(pkg)) return
        if (pkg.contains("launcher")) return

        val now = System.currentTimeMillis()
        if (pkg == lastUnlockedPackage && now < unlockUntil) return

        val intent = Intent(this, LockActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra("target_package", pkg)
        }
        startActivity(intent)
    }

    override fun onInterrupt() {}

    companion object {
        var onAppUnlocked: ((String) -> Unit)? = null
    }
}
