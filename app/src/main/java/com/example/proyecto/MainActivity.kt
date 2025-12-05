package com.example.proyecto

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.EditText
class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "nombres"
        const val EXTRA_APELLIDO = "apellido"
        const val EXTRA_NUMERO = "numero"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.ptnombre)
        val etApellido = findViewById<EditText>(R.id.ptapellido)
        val etNumero = findViewById<EditText>(R.id.numnumero)
        val boton = findViewById<Button>(R.id.btnNavegacion)

        boton.setOnClickListener {
            val nombre = etNombre.text.toString()
            val apellido = etApellido.text.toString()
            val numero = etNumero.text.toString()

            val intent = Intent(this, SegundaActivity::class.java).apply {
                putExtra(EXTRA_NOMBRE, nombre)
                putExtra(EXTRA_APELLIDO, apellido)
                putExtra(EXTRA_NUMERO, numero)
            }

            startActivity(intent)
        }
    }
}