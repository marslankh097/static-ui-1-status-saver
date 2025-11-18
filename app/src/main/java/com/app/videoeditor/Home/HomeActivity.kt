package com.app.videoeditor.Home

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.app.videoeditor.R

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val items = listOf(
            Pair("WhatsApp", R.drawable.sp_icon),
            Pair("WA Business", R.drawable.sp_icon),
            Pair("Instagram", R.drawable.sp_icon),
            Pair("TikTok", R.drawable.sp_icon),
            Pair("Likee", R.drawable.sp_icon),
            Pair("Facebook", R.drawable.sp_icon),
            Pair("SnackVideo", R.drawable.sp_icon)
        )

    //    val container = findViewById<ConstraintLayout>(R.id.containerLayout)  for activity_home2
        val container = findViewById<LinearLayout>(R.id.containerLayout)

        for (item in items) {
            val view = layoutInflater.inflate(R.layout.mini_card, container, false)

            view.findViewById<ImageView>(R.id.icon).setImageResource(item.second)
            view.findViewById<TextView>(R.id.title).text = item.first

            view.setOnClickListener {
                Toast.makeText(this, "${item.first} clicked", Toast.LENGTH_SHORT).show()
            }
            container.addView(view)
        }
    }
}