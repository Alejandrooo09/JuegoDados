package com.example.juegodadosaf

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class GameActivity : AppCompatActivity() {

    private lateinit var jugador1: Jugador
    private lateinit var jugador2: Jugador
    private var modo = 0 // 0 = PvP, 1 = PvE
    private val maxTiradas = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        // Recuperar modo y victorias previas (si las hay)
        modo = intent.getIntExtra("modo", 0)
        val ganadas1 = intent.getIntExtra("ganadas1", 0)
        val ganadas2 = intent.getIntExtra("ganadas2", 0)

        jugador1 = Jugador("Jugador 1", ganadas = ganadas1)
        jugador2 = if (modo == 0)
            Jugador("Jugador 2", ganadas = ganadas2)
        else
            Jugador("Máquina", ganadas = ganadas2)

        val dado1 = findViewById<ImageView>(R.id.dado1)
        val dado2 = findViewById<ImageView>(R.id.dado2)
        val txtStats1 = findViewById<TextView>(R.id.txtStats1)
        val txtStats2 = findViewById<TextView>(R.id.txtStats2)
        val btnJ1 = findViewById<Button>(R.id.btnJugador1)
        val btnJ2 = findViewById<Button>(R.id.btnJugador2)
        val btnReset = findViewById<Button>(R.id.btnReiniciarPartida)
        val btnResetJuego = findViewById<Button>(R.id.btnReiniciarJuego)
        val btnVolverMenu = findViewById<Button>(R.id.btnVolverMenu)

        fun actualizar() {
            txtStats1.text =
                "Ganadas: ${jugador1.ganadas}\nPuntos: ${jugador1.puntos}\nTiradas: ${jugador1.tiradas}"
            txtStats2.text =
                "Ganadas: ${jugador2.ganadas}\nPuntos: ${jugador2.puntos}\nTiradas: ${jugador2.tiradas}"
        }

        fun tirarDado(
            img: ImageView,
            jugador: Jugador,
            boton: Button,
            onFinish: (() -> Unit)? = null
        ) {
            if (jugador.tiradas >= maxTiradas) {
                Toast.makeText(this, "${jugador.nombre} ya ha tirado 5 veces", Toast.LENGTH_SHORT).show()
                return
            }

            boton.isEnabled = false // evitar doble click

            val anim = AnimationUtils.loadAnimation(this, R.anim.shake)
            img.startAnimation(anim)

            Handler().postDelayed({
                val valor = Random.nextInt(1, 7)
                val resId = resources.getIdentifier("dado$valor", "drawable", packageName)
                img.setImageResource(resId)

                jugador.puntos += valor
                jugador.tiradas++
                actualizar()

                if (jugador.tiradas < maxTiradas) boton.isEnabled = true

                onFinish?.invoke()

                if (jugador1.tiradas >= maxTiradas && jugador2.tiradas >= maxTiradas) {
                    val ganador = when {
                        jugador1.puntos > jugador2.puntos -> jugador1
                        jugador2.puntos > jugador1.puntos -> jugador2
                        else -> null
                    }
                    ganador?.ganadas = ganador.ganadas + 1

                    val intent = Intent(this, WinnerActivity::class.java)
                    intent.putExtra("ganador", ganador?.nombre ?: "Empate")
                    intent.putExtra("modo", modo)
                    intent.putExtra("ganadas1", jugador1.ganadas)
                    intent.putExtra("ganadas2", jugador2.ganadas)
                    startActivity(intent)
                    finish()
                }

            }, 500)
        }

        btnJ1.setOnClickListener {
            tirarDado(dado1, jugador1, btnJ1) {
                if (modo == 1) {
                    Handler().postDelayed({
                        tirarDado(dado2, jugador2, btnJ2)
                    }, 1000)
                }
            }
        }

        if (modo == 0) {
            btnJ2.setOnClickListener { tirarDado(dado2, jugador2, btnJ2) }
        } else {
            btnJ2.isEnabled = false
            btnJ2.text = "Máquina"
        }

        btnReset.setOnClickListener {
            jugador1.puntos = 0; jugador1.tiradas = 0
            jugador2.puntos = 0; jugador2.tiradas = 0
            dado1.setImageResource(R.drawable.dado_pregunta)
            dado2.setImageResource(R.drawable.dado_pregunta)
            actualizar()
        }

        btnResetJuego.setOnClickListener {
            jugador1 = Jugador("Jugador 1")
            jugador2 = if (modo == 0) Jugador("Jugador 2") else Jugador("Máquina")
            dado1.setImageResource(R.drawable.dado_pregunta)
            dado2.setImageResource(R.drawable.dado_pregunta)
            actualizar()
        }

        btnVolverMenu.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        actualizar()
    }
}
