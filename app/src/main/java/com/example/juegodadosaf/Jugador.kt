package com.example.juegodadosaf

data class Jugador(
    var nombre: String,
    var puntos: Int = 0,
    var tiradas: Int = 0,
    var ganadas: Int = 0
)