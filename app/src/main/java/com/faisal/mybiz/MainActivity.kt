package com.faisal.mybiz

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

/** Initial Android UI shell; feature screens must be ported from the Tkinter desktop UI. */
class MainActivity : Activity() {
    private lateinit var database: MyBizDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        database = MyBizDatabase(this)
        database.writableDatabase // Creates private offline database on first launch.
        val navy = 0xFF0B2A5B.toInt()
        val teal = 0xFF0F766E.toInt()
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24, 24, 24, 24); setBackgroundColor(0xFFF3F6FA.toInt()) }
        val title = TextView(this).apply { text = "MyBiz"; textSize = 30f; setTextColor(navy); typeface = Typeface.DEFAULT_BOLD; gravity = Gravity.CENTER; setPadding(0, 18, 0, 4) }
        val subtitle = TextView(this).apply { text = "Business Digital Management System"; textSize = 14f; setTextColor(0xFF64748B.toInt()); gravity = Gravity.CENTER; setPadding(0, 0, 0, 24) }
        root.addView(title); root.addView(subtitle)
        val scroll = ScrollView(this)
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val modules = listOf(
            "Al-Umer Market" to "Shops, tenants, rent collection and rent history",
            "Mubarak Marque Hall" to "Event bookings, booking payments and expenses",
            "Personal Ledger" to "Partners, pool money, shares and payments",
            "Reports & Backup" to "Reports, export and offline data backup",
            "System Management" to "Profile, security, password and themes"
        )
        modules.forEach { (name, description) ->
            val card = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(18, 16, 18, 16); setBackgroundColor(-1) }
            val heading = TextView(this).apply { text = name; textSize = 19f; typeface = Typeface.DEFAULT_BOLD; setTextColor(navy) }
            val detail = TextView(this).apply { text = description; textSize = 14f; setTextColor(0xFF475569.toInt()); setPadding(0, 6, 0, 12) }
            val button = Button(this).apply { text = "Open module"; setTextColor(teal); setOnClickListener { Toast.makeText(this@MainActivity, "$name screen is not ported yet", Toast.LENGTH_LONG).show() } }
            card.addView(heading); card.addView(detail); card.addView(button)
            val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT); params.setMargins(0, 0, 0, 14); list.addView(card, params)
        }
        scroll.addView(list); root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }
}
