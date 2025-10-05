package com.example.myapplication
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.view.View

class OverlayView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private val paint = Paint().apply {
        color = Color.YELLOW
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    // rectangle coordinates
    var rect: Rect? = null
        private set

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        // define rectangle in center (e.g. 80% width, 40% height)
        val boxWidth = (w * 0.8).toInt()
        val boxHeight = (h * 0.4).toInt()
        val left = (w - boxWidth) / 2
        val top = (h - boxHeight) / 2
        rect = Rect(left, top, left + boxWidth, top + boxHeight)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        rect?.let { canvas.drawRect(it, paint) }
    }
}
