package com.newoether.agora.util

import android.content.Context
import android.os.PowerManager

class GenerationWakeLock(context: Context) {
    private val powerManager = context.getSystemService(Context.POWER_SERVICE) as PowerManager
    private var screenWakeLock: PowerManager.WakeLock? = null

    fun acquireScreen() {
        if (screenWakeLock == null) {
            screenWakeLock = powerManager.newWakeLock(
                PowerManager.SCREEN_BRIGHT_WAKE_LOCK or PowerManager.ACQUIRE_CAUSES_WAKEUP,
                "Agora:GenerationScreen"
            ).apply {
                setReferenceCounted(false)
                acquire()
            }
        }
    }

    fun release() {
        screenWakeLock?.let {
            if (it.isHeld) it.release()
            screenWakeLock = null
        }
    }
}
