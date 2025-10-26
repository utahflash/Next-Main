package com.example.a3143_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast


class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val et_user: EditText = findViewById(R.id.et_user)
        val et_pass: EditText = findViewById(R.id.et_pass)
        val btn_register: Button = findViewById(R.id.btn_register)
        val gender: RadioGroup = findViewById(R.id.gender)
        val centang: CheckBox = findViewById(R.id.centang)
        val spinner: Spinner = findViewById( R.id.spinnerDomisili)


        btn_register.setOnClickListener {
            val username = et_user.text.toString()

            val pindah: Intent = Intent (this, Dasboard::class.java)

            pindah.putExtra("nama", username)

            startActivity(pindah)

            val pilihgenderID = gender.checkedRadioButtonId
            val pilihgender = when (pilihgenderID){
                R.id.lanang -> "Pria"
                R.id.betina -> "wanita"
                else -> "Tidak diketahui"
            }

            val diCentang = centang.isChecked

            val kota = spinner.selectedItem.toString()
            Toast.makeText(this, "Kota: $kota", Toast.LENGTH_SHORT).show()
        }
    }
}