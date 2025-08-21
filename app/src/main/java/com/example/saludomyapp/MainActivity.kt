package com.example.saludomyapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Habilita que la app use toda la pantalla (Edge to Edge)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Ajusta los paddings según las barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Lógica del saludo
        val editNombre = findViewById<EditText>(R.id.editNombre)
        val editEdad = findViewById<EditText>(R.id.editEdad)
        val btnSaludar = findViewById<Button>(R.id.btnSaludar)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnSaludar.setOnClickListener {
            val nombre = editNombre.text.toString()
            val edad = editEdad.text.toString()

            if (nombre.isEmpty() || edad.isEmpty()) {
                txtResultado.text = "Por favor, escribe tu nombre y edad."
            } else {
                txtResultado.text = "Hola $nombre, tienes $edad años."
            }
        }
    }
}
