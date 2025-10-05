package com.example.myapplication.modelo

import kotlin.math.PI

class FiguraModelo {

    fun calcularAreaRectangulo(base: Double, altura: Double): Double {
        return base * altura
    }

    fun calcularPerimetroRectangulo(base: Double, altura: Double): Double {
        return 2 * (base + altura)
    }

    fun calcularAreaTriangulo(base: Double, altura: Double): Double {
        return (base * altura) / 2
    }

    fun calcularPerimetroTriangulo(lado1: Double, lado2: Double, lado3: Double): Double {
        return lado1 + lado2 + lado3
    }

    fun esTrianguloValido(lado1: Double, lado2: Double, lado3: Double): Boolean {
        return (lado1 + lado2 > lado3) &&
                (lado1 + lado3 > lado2) &&
                (lado2 + lado3 > lado1)
    }

    fun calcularAreaCirculo(radio: Double): Double {
        return PI * radio * radio
    }

    fun calcularPerimetroCirculo(radio: Double): Double {
        return 2 * PI * radio
    }

    fun esValorPositivo(valor: Double): Boolean {
        return valor > 0
    }

    fun sonValoresPositivos(vararg valores: Double): Boolean {
        return valores.all { it > 0 }
    }
}