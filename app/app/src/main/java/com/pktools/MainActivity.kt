package com.pktools

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.content.Intent
import android.net.Uri

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)

        val title = TextView(this)
        title.text = "PK TOOLS"
        title.textSize = 28f
        layout.addView(title)

        val button = Button(this)
        button.text = "WALLET CONNECTION"

        button.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://easypay.press")
            )
            startActivity(intent)
        }

        layout.addView(button)
        setContentView(layout)
    }
}
