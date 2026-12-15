package com.xusan.djpro

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val text = TextView(this)
    text.text = "XUSAN DJ PRO"
    text.textSize = 28f
    text.gravity = android.view.Gravity.CENTER

    setContentView(text)
}

}
