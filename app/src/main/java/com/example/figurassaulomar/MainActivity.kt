package com.example.figurassaulomar


import android.os.Bundle
import android.view.LayoutInflater
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private fun toD(s: String): Double? =
        s.replace(",", ".").toDoubleOrNull()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnTri = findViewById<LinearLayout>(R.id.btnTriangulo)
        val btnTrap = findViewById<LinearLayout>(R.id.btnTrapecio)
        val btnCirc = findViewById<LinearLayout>(R.id.btnCirculo)

        btnTri.setOnClickListener { showTrianguloDialog() }
        btnTrap.setOnClickListener { showTrapecioDialog() }
        btnCirc.setOnClickListener { showCirculoDialog() }
    }

    private fun showTrianguloDialog() {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_triangulo, null)
        val etBase = view.findViewById<EditText>(R.id.etBase)
        val etAltura = view.findViewById<EditText>(R.id.etAltura)
        val etLadoA = view.findViewById<EditText>(R.id.etLadoA)
        val etLadoB = view.findViewById<EditText>(R.id.etLadoB)
        val etLadoC = view.findViewById<EditText>(R.id.etLadoC)
        val tvRes = view.findViewById<TextView>(R.id.tvResultadoTri)

        val dlg = AlertDialog.Builder(this)
            .setView(view)
            .setPositiveButton("Calcular", null)
            .setNegativeButton("Cerrar", null)
            .create()

        dlg.setOnShowListener {
            dlg.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val b = toD(etBase.text.toString())
                val h = toD(etAltura.text.toString())
                val a = toD(etLadoA.text.toString())
                val bb = toD(etLadoB.text.toString())
                val c = toD(etLadoC.text.toString())

                if (b == null || h == null) {
                    tvRes.text = "Ingresa base y altura válidas."
                    return@setOnClickListener
                }
                val area = (b * h) / 2.0
                val perimetro = if (a != null && bb != null && c != null) a + bb + c else null

                tvRes.text = if (perimetro != null)
                    "Área = ${"%.3f".format(area)}\nPerímetro = ${"%.3f".format(perimetro)}"
                else
                    "Área = ${"%.3f".format(area)}\n(Ingresa 3 lados para perímetro)"
            }
        }
        dlg.show()
    }

    private fun showTrapecioDialog() {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_trapecio, null)
        val etB = view.findViewById<EditText>(R.id.etBaseMayor)
        val etb = view.findViewById<EditText>(R.id.etBaseMenor)
        val eth = view.findViewById<EditText>(R.id.etAlturaTrap)
        val etL1 = view.findViewById<EditText>(R.id.etLado1)
        val etL2 = view.findViewById<EditText>(R.id.etLado2)
        val tvRes = view.findViewById<TextView>(R.id.tvResultadoTrap)

        val dlg = AlertDialog.Builder(this)
            .setView(view)
            .setPositiveButton("Calcular", null)
            .setNegativeButton("Cerrar", null)
            .create()

        dlg.setOnShowListener {
            dlg.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val B = toD(etB.text.toString())
                val b = toD(etb.text.toString())
                val h = toD(eth.text.toString())
                val l1 = toD(etL1.text.toString())
                val l2 = toD(etL2.text.toString())

                if (B == null || b == null || h == null) {
                    tvRes.text = "Ingresa B, b y h válidos."
                    return@setOnClickListener
                }
                val area = ((B + b) / 2.0) * h
                val perimetro = if (l1 != null && l2 != null) B + b + l1 + l2 else null

                tvRes.text = if (perimetro != null)
                    "Área = ${"%.3f".format(area)}\nPerímetro = ${"%.3f".format(perimetro)}"
                else
                    "Área = ${"%.3f".format(area)}\n(Ingresa lados para perímetro)"
            }
        }
        dlg.show()
    }

    private fun showCirculoDialog() {
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_circulo, null)
        val etR = view.findViewById<EditText>(R.id.etRadio)
        val tvRes = view.findViewById<TextView>(R.id.tvResultadoCirc)

        val dlg = AlertDialog.Builder(this)
            .setView(view)
            .setPositiveButton("Calcular", null)
            .setNegativeButton("Cerrar", null)
            .create()

        dlg.setOnShowListener {
            dlg.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val r = toD(etR.text.toString())
                if (r == null) {
                    tvRes.text = "Ingresa un radio válido."
                    return@setOnClickListener
                }
                val area = Math.PI * r * r
                val perimetro = 2 * Math.PI * r
                tvRes.text = "Área = ${"%.3f".format(area)}\nPerímetro = ${"%.3f".format(perimetro)}"
            }
        }
        dlg.show()
    }
}