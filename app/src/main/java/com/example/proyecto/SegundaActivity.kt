package com.example.proyecto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView


class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        val tvNombre = findViewById<TextView>(R.id.tvnombre)
        val tvApellido = findViewById<TextView>(R.id.tvapellido)
        val tvNumero = findViewById<TextView>(R.id.tvnumero)
        val botonVolver = findViewById<Button>(R.id.btnNavegacion2)

        val extras = intent.extras
        val nombre = extras?.getString(MainActivity.EXTRA_NOMBRE)
        val apellido = extras?.getString(MainActivity.EXTRA_APELLIDO)
        val numero = extras?.getString(MainActivity.EXTRA_NUMERO)

        tvNombre.text = nombre
        tvApellido.text = apellido
        tvNumero.text = numero

        botonVolver.setOnClickListener { finish() }
    }
}