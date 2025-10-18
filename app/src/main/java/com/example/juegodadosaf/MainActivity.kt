package com.example.juegodadosaf

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnJugar = findViewById<Button>(R.id.btnJugar)

        btnJugar.setOnClickListener {
            val opciones = arrayOf("Jugador vs Jugador", "Jugador vs Máquina")
            AlertDialog.Builder(this)
                .setTitle("Elige modo de juego")
                .setItems(opciones) { _, i ->
                    val intent = Intent(this, GameActivity::class.java)
                    intent.putExtra("modo", i) // 0 = PvP, 1 = PvE
                    startActivity(intent)
                }
                .show()
        }
    }
}
