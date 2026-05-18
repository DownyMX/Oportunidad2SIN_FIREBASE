package mx.edu.itesca.oportunidad2

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etDesc1: EditText
    private lateinit var etCant1: EditText
    private lateinit var etImporte1: EditText

    private lateinit var etDesc2: EditText
    private lateinit var etCant2: EditText
    private lateinit var etImporte2: EditText

    private lateinit var etDesc3: EditText
    private lateinit var etCant3: EditText
    private lateinit var etImporte3: EditText

    private lateinit var tvSubtotal: TextView
    private lateinit var tvIVA: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnFacturar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etDesc1    = findViewById(R.id.etDesc1)
        etCant1    = findViewById(R.id.etCant1)
        etImporte1 = findViewById(R.id.etImporte1)

        etDesc2    = findViewById(R.id.etDesc2)
        etCant2    = findViewById(R.id.etCant2)
        etImporte2 = findViewById(R.id.etImporte2)

        etDesc3    = findViewById(R.id.etDesc3)
        etCant3    = findViewById(R.id.etCant3)
        etImporte3 = findViewById(R.id.etImporte3)

        tvSubtotal  = findViewById(R.id.tvSubtotal)
        tvIVA       = findViewById(R.id.tvIVA)
        tvTotal     = findViewById(R.id.tvTotal)
        btnFacturar = findViewById(R.id.btnFacturar)

        val watcher = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) = calcularTotales()
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        listOf(etCant1, etImporte1, etCant2, etImporte2, etCant3, etImporte3)
            .forEach { it.addTextChangedListener(watcher) }

        btnFacturar.setOnClickListener {
            if (camposLlenos()) {
                Toast.makeText(this, "Factura generada correctamente", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun calcularTotales() {
        val subtotal = calcFila(etCant1, etImporte1) +
                calcFila(etCant2, etImporte2) +
                calcFila(etCant3, etImporte3)
        val iva   = subtotal * 0.16
        val total = subtotal + iva

        tvSubtotal.text = "$${"%.2f".format(subtotal)}"
        tvIVA.text      = "$${"%.2f".format(iva)}"
        tvTotal.text    = "$${"%.2f".format(total)}"
    }

    private fun calcFila(etCant: EditText, etImporte: EditText): Double {
        val cant    = etCant.text.toString().toDoubleOrNull() ?: 0.0
        val importe = etImporte.text.toString().toDoubleOrNull() ?: 0.0
        return cant * importe
    }

    private fun camposLlenos(): Boolean {
        return listOf(etDesc1, etCant1, etImporte1,
            etDesc2, etCant2, etImporte2,
            etDesc3, etCant3, etImporte3)
            .none { it.text.isBlank() }
    }
}