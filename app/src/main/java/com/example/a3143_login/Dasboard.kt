package com.example.a3143_login

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class Dasboard : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dasboard)

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DasboardFragment())
            .commit()


//        val tv_ucapan: TextView = findViewById(R.id.tv_ucapan)

        val usename = intent.getStringExtra("nama")

        val btn_situs = findViewById<Button>(R.id.btn_situs)
        btn_situs.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://amikom.ac.id"))
            startActivity(intent)
        }
    }
}