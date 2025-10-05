package com.example.myapplication.presentador

import com.example.myapplication.contrato.FiguraContract
import com.example.myapplication.modelo.FiguraModelo
import java.text.DecimalFormat

class FiguraPresentador(private var vista: FiguraContract.Vista?) : FiguraContract.Presentador {

    private val modelo = FiguraModelo()
    private val formatoDecimal = DecimalFormat("#.##")

    override fun calcularAreaRectangulo(base: Double, altura: Double) {
        if (!validarValores(base, altura)) {
            vista?.mostrarError("La base y altura deben ser valores positivos")
            return
        }

        val area = modelo.calcularAreaRectangulo(base, altura)
        val resultado = "Área: ${formatoDecimal.format(area)} unidades²"
        vista?.mostrarAreaRectangulo(resultado)
    }

    override fun calcularPerimetroRectangulo(base: Double, altura: Double) {
        if (!validarValores(base, altura)) {
            vista?.mostrarError("La base y altura deben ser valores positivos")
            return
        }

        val perimetro = modelo.calcularPerimetroRectangulo(base, altura)
        val resultado = "Perímetro: ${formatoDecimal.format(perimetro)} unidades"
        vista?.mostrarPerimetroRectangulo(resultado)
    }

    override fun calcularAreaTriangulo(base: Double, altura: Double) {
        if (!validarValores(base, altura)) {
            vista?.mostrarError("La base y altura deben ser valores positivos")
            return
        }

        val area = modelo.calcularAreaTriangulo(base, altura)
        val resultado = "Área: ${formatoDecimal.format(area)} unidades²"
        vista?.mostrarAreaTriangulo(resultado)
    }

    override fun calcularPerimetroTriangulo(lado1: Double, lado2: Double, lado3: Double) {
        if (!validarValores(lado1, lado2, lado3)) {
            vista?.mostrarError("Los lados deben ser valores positivos")
            return
        }

        if (!modelo.esTrianguloValido(lado1, lado2, lado3)) {
            vista?.mostrarError("Los valores ingresados no forman un triángulo válido")
            return
        }

        val perimetro = modelo.calcularPerimetroTriangulo(lado1, lado2, lado3)
        val resultado = "Perímetro: ${formatoDecimal.format(perimetro)} unidades"
        vista?.mostrarPerimetroTriangulo(resultado)
    }

    override fun calcularAreaCirculo(radio: Double) {
        if (!validarValores(radio)) {
            vista?.mostrarError("El radio debe ser un valor positivo")
            return
        }

        val area = modelo.calcularAreaCirculo(radio)
        val resultado = "Área: ${formatoDecimal.format(area)} unidades²"
        vista?.mostrarAreaCirculo(resultado)
    }

    override fun calcularPerimetroCirculo(radio: Double) {
        if (!validarValores(radio)) {
            vista?.mostrarError("El radio debe ser un valor positivo")
            return
        }

        val perimetro = modelo.calcularPerimetroCirculo(radio)
        val resultado = "Perímetro: ${formatoDecimal.format(perimetro)} unidades"
        vista?.mostrarPerimetroCirculo(resultado)
    }

    private fun validarValores(vararg valores: Double): Boolean {
        return modelo.sonValoresPositivos(*valores)
    }

    override fun destruir() {
        vista = null
    }
}