package com.example.juegodadosaf

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WinnerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_winner)

        val ganador = intent.getStringExtra("ganador")
        val modo = intent.getIntExtra("modo", 0)
        val ganadas1 = intent.getIntExtra("ganadas1", 0)
        val ganadas2 = intent.getIntExtra("ganadas2", 0)

        val txtWinner = findViewById<TextView>(R.id.txtWinner)
        val txtMarcador = findViewById<TextView>(R.id.txtMarcador)
        val imgCrown = findViewById<ImageView>(R.id.imgCrown)
        val btnVolverInicio = findViewById<Button>(R.id.btnVolverInicio)
        val btnVolverJuego = findViewById<Button>(R.id.btnVolverJuego)

        // Mostrar texto de ganador
        if (ganador == "Empate") {
            txtWinner.text = "¡EMPATE!"
            imgCrown.setImageResource(android.R.color.transparent)
        } else {
            txtWinner.text = "¡$ganador HA GANADO!"
            imgCrown.setImageResource(R.drawable.victoria)
        }

        // Mostrar marcador de victorias acumuladas
        val textoJugador2 = if (modo == 0) "Jugador 2" else "Máquina"
        txtMarcador.text = "Marcador:\nJugador 1: $ganadas1 victorias\n$textoJugador2: $ganadas2 victorias"

        // Volver al menú principal
        btnVolverInicio.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        // Volver al juego manteniendo las victorias
        btnVolverJuego.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("modo", modo)
            intent.putExtra("ganadas1", ganadas1)
            intent.putExtra("ganadas2", ganadas2)
            startActivity(intent)
            finish()
        }
    }
}
