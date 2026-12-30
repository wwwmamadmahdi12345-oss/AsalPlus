package com.asalplus.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.rgb(12, 12, 12))
        layout.setPadding(24, 24, 24, 24)

        val title = TextView(this)
        title.text = "👑 عسل پلاس"
        title.textSize = 32f
        title.setTextColor(Color.rgb(212, 175, 55))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "شبکه اجتماعی ویژه عسل‌آباد"
        subtitle.textSize = 18f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)

        val buttons = listOf(
            "🏠 خانه",
            "💬 پیام‌رسان",
            "🛍 فروشگاه",
            "💎 پروفایل پلاس",
            "📊 آمار"
        )

        for (item in buttons) {
            val button = TextView(this)
            button.text = item
            button.textSize = 20f
            button.gravity = Gravity.CENTER
            button.setTextColor(Color.WHITE)
            button.setBackgroundColor(Color.rgb(45, 38, 18))

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            )
            params.setMargins(0, 12, 0, 0)
            layout.addView(button, params)
        }

        setContentView(layout)
    }
}
