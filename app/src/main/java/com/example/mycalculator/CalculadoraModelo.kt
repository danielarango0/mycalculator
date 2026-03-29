package com.example.mycalculator

// Calcula
class CalculadoraModel {
    fun realizarOperacion(n1: Double, n2: Double, operacion: String): Double {
        return when (operacion) {
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> if (n2 != 0.0) n1 / n2 else 0.0
            else -> n2
        }
    }
}