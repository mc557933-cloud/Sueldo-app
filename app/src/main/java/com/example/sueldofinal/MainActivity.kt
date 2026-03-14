package com.example.sueldofinal

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etHoras = findViewById<EditText>(R.id.etHoras)
        val etValor = findViewById<EditText>(R.id.etValor)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val horasTexto = etHoras.text.toString().trim()
            val valorTexto = etValor.text.toString().trim()

            if (nombre.isEmpty()) {
                etNombre.error = "Ingrese el nombre"
                return@setOnClickListener
            }

            if (horasTexto.isEmpty()) {
                etHoras.error = "Ingrese las horas"
                return@setOnClickListener
            }

            if (valorTexto.isEmpty()) {
                etValor.error = "Ingrese el valor por hora"
                return@setOnClickListener
            }

            val horas = horasTexto.toDoubleOrNull()
            val valorHora = valorTexto.toDoubleOrNull()

            if (horas == null) {
                etHoras.error = "Número inválido"
                return@setOnClickListener
            }

            if (valorHora == null) {
                etValor.error = "Número inválido"
                return@setOnClickListener
            }

            val subtotal = horas * valorHora
            val descuento = subtotal * 0.0945
            val total = subtotal - descuento

            tvResultado.text = "El pago para $nombre es de $${String.format("%.2f", total)}"
        }
    }
}