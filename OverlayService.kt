package com.dimasxlegit.tools

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var bubble: View? = null
    private var panel: View? = null
    private var crosshair: View? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }

    private fun params(width: Int, height: Int, gravity: Int = Gravity.TOP or Gravity.START) =
        WindowManager.LayoutParams(
            width, height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { this.gravity = gravity; x = 30; y = 220 }

    private fun text(value: String, size: Float = 15f) = TextView(this).apply {
        text = value; textSize = size; setTextColor(Color.WHITE)
        setPadding(18, 12, 18, 12); setTypeface(null, Typeface.BOLD)
    }

    private fun showBubble() {
        if (bubble != null) return
        val b = text("DX", 18f).apply {
            setBackgroundColor(Color.rgb(185, 15, 25))
            setOnClickListener { showPanel() }
            var sx = 0; var sy = 0; var wx = 0; var wy = 0
            setOnTouchListener { _, e ->
                val p = bubble?.layoutParams as? WindowManager.LayoutParams
                when (e.action) {
                    MotionEvent.ACTION_DOWN -> { sx=e.rawX.toInt(); sy=e.rawY.toInt(); wx=p?.x ?: 30; wy=p?.y ?: 220; true }
                    MotionEvent.ACTION_MOVE -> { if (p != null) { p.x=wx+(e.rawX.toInt()-sx); p.y=wy+(e.rawY.toInt()-sy); wm.updateViewLayout(bubble, p) }; true }
                    MotionEvent.ACTION_UP -> { performClick(); true }
                    else -> true
                }
            }
        }
        bubble = b
        wm.addView(b, params(64, 58))
    }

    private fun showPanel() {
        if (panel != null) { wm.removeView(panel); panel = null; return }
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 12, 12, 12)
            setBackgroundColor(Color.rgb(22, 22, 22))
        }
        box.addView(text("DIMAS X LEGIT"))
        fun action(title: String, click: () -> Unit) {
            val t = text(title).apply {
                setBackgroundColor(Color.rgb(145, 18, 28))
                setOnClickListener { click() }
            }
            box.addView(t)
        }
        action("CROSSHAIR: ON / OFF") { toggleCrosshair() }
        action("TUTUP PANEL") { panel?.let { wm.removeView(it) }; panel = null }
        action("MATIKAN FLOATING") { stopSelf() }
        panel = box
        wm.addView(box, params(245, WindowManager.LayoutParams.WRAP_CONTENT))
    }

    private fun toggleCrosshair() {
        if (crosshair != null) {
            wm.removeView(crosshair); crosshair = null; return
        }
        val mark = TextView(this).apply {
            text = "+"
            textSize = 38f
            setTextColor(Color.RED)
            gravity = Gravity.CENTER
            setShadowLayer(5f, 0f, 0f, Color.BLACK)
        }
        val lp = WindowManager.LayoutParams(
            90, 90, WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.CENTER }
        crosshair = mark
        wm.addView(mark, lp)
    }

    override fun onDestroy() {
        listOfNotNull(panel, crosshair, bubble).forEach { try { wm.removeView(it) } catch (_: Exception) {} }
        panel = null; crosshair = null; bubble = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
