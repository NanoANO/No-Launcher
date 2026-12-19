package dev.z4z0.nolauncher

import android.app.Activity
import android.view.MotionEvent

class MainActivity : Activity() {
    override fun onTouchEvent(event: MotionEvent): Boolean = true
    override fun onBackPressed() = Unit
}
