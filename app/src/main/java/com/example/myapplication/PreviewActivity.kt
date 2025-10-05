package com.example.myapplication

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity


class PreviewActivity : ComponentActivity() {

    companion object {
        var bitmap: android.graphics.Bitmap? = null
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preview)

        val imageView = findViewById<ImageView>(R.id.imageViewPreview)
        val btnOk = findViewById<Button>(R.id.btnOk)

        bitmap?.let {
            imageView.setImageBitmap(it)
        }

        btnOk.setOnClickListener {
            // Finish or save the image
            finish()
        }
    }
}