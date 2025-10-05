package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.contrato.FiguraContract
import com.example.myapplication.presentador.FiguraPresentador

class MainActivity : AppCompatActivity(), FiguraContract.Vista {

    private lateinit var presentador: FiguraContract.Presentador

    private lateinit var etBaseRectangulo: EditText
    private lateinit var etAlturaRectangulo: EditText
    private lateinit var btnAreaRectangulo: Button
    private lateinit var btnPerimetroRectangulo: Button
    private lateinit var tvResultadoRectangulo: TextView

    private lateinit var etBaseTriangulo: EditText
    private lateinit var etAlturaTriangulo: EditText
    private lateinit var etLado1: EditText
    private lateinit var etLado2: EditText
    private lateinit var etLado3: EditText
    private lateinit var btnAreaTriangulo: Button
    private lateinit var btnPerimetroTriangulo: Button
    private lateinit var tvResultadoTriangulo: TextView

    private lateinit var etRadioCirculo: EditText
    private lateinit var btnAreaCirculo: Button
    private lateinit var btnPerimetroCirculo: Button
    private lateinit var tvResultadoCirculo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        presentador = FiguraPresentador(this)

        inicializarComponentes()
        configurarEventos()
    }

    private fun inicializarComponentes() {
        etBaseRectangulo = findViewById(R.id.et_base_rectangulo)
        etAlturaRectangulo = findViewById(R.id.et_altura_rectangulo)
        btnAreaRectangulo = findViewById(R.id.btn_area_rectangulo)
        btnPerimetroRectangulo = findViewById(R.id.btn_perimetro_rectangulo)
        tvResultadoRectangulo = findViewById(R.id.tv_resultado_rectangulo)

        etBaseTriangulo = findViewById(R.id.et_base_triangulo)
        etAlturaTriangulo = findViewById(R.id.et_altura_triangulo)
        etLado1 = findViewById(R.id.et_lado1_triangulo)
        etLado2 = findViewById(R.id.et_lado2_triangulo)
        etLado3 = findViewById(R.id.et_lado3_triangulo)
        btnAreaTriangulo = findViewById(R.id.btn_area_triangulo)
        btnPerimetroTriangulo = findViewById(R.id.btn_perimetro_triangulo)
        tvResultadoTriangulo = findViewById(R.id.tv_resultado_triangulo)

        etRadioCirculo = findViewById(R.id.et_radio_circulo)
        btnAreaCirculo = findViewById(R.id.btn_area_circulo)
        btnPerimetroCirculo = findViewById(R.id.btn_perimetro_circulo)
        tvResultadoCirculo = findViewById(R.id.tv_resultado_circulo)
    }

    private fun configurarEventos() {
        btnAreaRectangulo.setOnClickListener {
            val base = obtenerValor(etBaseRectangulo)
            val altura = obtenerValor(etAlturaRectangulo)
            presentador.calcularAreaRectangulo(base, altura)
        }

        btnPerimetroRectangulo.setOnClickListener {
            val base = obtenerValor(etBaseRectangulo)
            val altura = obtenerValor(etAlturaRectangulo)
            presentador.calcularPerimetroRectangulo(base, altura)
        }

        btnAreaTriangulo.setOnClickListener {
            val base = obtenerValor(etBaseTriangulo)
            val altura = obtenerValor(etAlturaTriangulo)
            presentador.calcularAreaTriangulo(base, altura)
        }

        btnPerimetroTriangulo.setOnClickListener {
            val lado1 = obtenerValor(etLado1)
            val lado2 = obtenerValor(etLado2)
            val lado3 = obtenerValor(etLado3)
            presentador.calcularPerimetroTriangulo(lado1, lado2, lado3)
        }

        btnAreaCirculo.setOnClickListener {
            val radio = obtenerValor(etRadioCirculo)
            presentador.calcularAreaCirculo(radio)
        }

        btnPerimetroCirculo.setOnClickListener {
            val radio = obtenerValor(etRadioCirculo)
            presentador.calcularPerimetroCirculo(radio)
        }
    }

    private fun obtenerValor(editText: EditText): Double {
        return try {
            editText.text.toString().toDouble()
        } catch (e: NumberFormatException) {
            0.0
        }
    }

    override fun mostrarAreaRectangulo(resultado: String) {
        tvResultadoRectangulo.text = resultado
    }

    override fun mostrarPerimetroRectangulo(resultado: String) {
        tvResultadoRectangulo.text = resultado
    }

    override fun mostrarAreaTriangulo(resultado: String) {
        tvResultadoTriangulo.text = resultado
    }

    override fun mostrarPerimetroTriangulo(resultado: String) {
        tvResultadoTriangulo.text = resultado
    }

    override fun mostrarAreaCirculo(resultado: String) {
        tvResultadoCirculo.text = resultado
    }

    override fun mostrarPerimetroCirculo(resultado: String) {
        tvResultadoCirculo.text = resultado
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presentador.destruir()
    }
}