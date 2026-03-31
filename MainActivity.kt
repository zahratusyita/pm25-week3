package com.example.zahrafile
import com.example.zahrafile.R
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        val etName = findViewById<EditText>(R.id.etName)
        val btnSayHello = findViewById<Button>(R.id.btnSayHello)
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        val cardResult = findViewById<CardView>(R.id.cardResult)

        // Event Click
        btnSayHello.setOnClickListener {
            val name = etName.text.toString()

            if (name.isNotEmpty()) {
                tvGreeting.text = "Halo, $name!"
                cardResult.visibility = View.VISIBLE
            } else {
                etName.error = "Nama tidak boleh kosong"
            }
        }
    }
}