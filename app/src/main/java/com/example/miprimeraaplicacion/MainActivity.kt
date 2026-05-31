package com.example.miprimeraaplicacion

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Llamamos al método que encapsula la navegación
        configurarNavegacion()
    }

    // Método que encapsula la lógica de navegación entre pantallas
    private fun configurarNavegacion() {
        val btnNavigate = findViewById<Button>(R.id.btnNavigate)

        btnNavigate.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }
}