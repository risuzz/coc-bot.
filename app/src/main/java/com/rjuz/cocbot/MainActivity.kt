package com.rjuz.cocbot

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

override fun onCreate(savedInstanceState: Bundle?) {
super.onCreate(savedInstanceState)

val rootLayout = LinearLayout(this).apply {
orientation = LinearLayout.VERTICAL
gravity = Gravity.CENTER
setPadding(64, 64, 64, 64)
}

val titleText = TextView(this).apply {
text = "CoC Bot Control Center"
textSize = 22f
gravity = Gravity.CENTER
setPadding(0, 0, 0, 48)
}

val actionButton = Button(this).apply {
text = "Kích Hoạt Bot"
setOnClickListener {
Toast.makeText(this@MainActivity, "Đã khởi chạy Rjuz CoC Engine", Toast.LENGTH_SHORT).show()
}
}

rootLayout.addView(titleText)
rootLayout.addView(actionButton)

setContentView(rootLayout)
}
}
