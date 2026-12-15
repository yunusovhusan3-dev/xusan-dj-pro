package com.xusan.djpro

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "XUSAN DJ PRO"
        text.textSize = 28f
        text.gravity = Gravity.CENTER

        setContentView(text)
    }
}
