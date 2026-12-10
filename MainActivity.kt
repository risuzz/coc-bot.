package com.rjuz.cocbot

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 60, 60, 60)
        }

        val statusText = TextView(this).apply {
            text = "CoC Bot: Đang chờ lệnh"
            textSize = 20f
        }

        val startButton = Button(this).apply {
            text = "Khởi chạy Service"
            setOnClickListener {
                statusText.text = "CoC Bot: Đang chạy"
                Toast.makeText(this@MainActivity, "Đã gửi lệnh kích hoạt", Toast.LENGTH_SHORT).show()
            }
        }

        layout.addView(statusText)
        layout.addView(startButton)

        setContentView(layout)
    }
}
