package com.example.tugasaplikasiandro1

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvUsername = findViewById<TextView>(R.id.tvUsername)
        val username = intent.getStringExtra("username")
        tvUsername.text = username ?: "Admin Inventaris"

        val cardProduct = findViewById<MaterialCardView>(R.id.cardProduct)
        val cardSupplier = findViewById<MaterialCardView>(R.id.cardSupplier)

        cardProduct.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java)
            startActivity(intent)
        }

        cardSupplier.setOnClickListener {
            val intent = Intent(this, SupplierListActivity::class.java)
            startActivity(intent)
        }
    }
}
