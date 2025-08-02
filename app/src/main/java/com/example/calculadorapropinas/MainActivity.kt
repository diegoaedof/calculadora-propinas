package com.example.calculadorapropinas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.example.calculadorapropinas.utils.CalculadoraUtils

class MainActivity : ComponentActivity() {
    private val calculadoraUtils = CalculadoraUtils()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etTotalAmount = findViewById<EditText>(R.id.et_total_amount)
        val rgTipPercentage = findViewById<RadioGroup>(R.id.rg_tip_percentage)
        val rbCustomTip = findViewById<RadioButton>(R.id.rb_custom_tip_percentage)
        val etCustomTip = findViewById<EditText>(R.id.et_custom_tip_percentage)
        val tvCustomTipPercentage = findViewById<TextView>(R.id.tv_custom_tip_percentage)
        val tvTipAmount = findViewById<TextView>(R.id.tv_tip_amount)
        val tvTotalAmount = findViewById<TextView>(R.id.tv_total_amount)
        val btnReset = findViewById<Button>(R.id.btn_reset)

        val customTipWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                tvCustomTipPercentage.visibility = TextView.VISIBLE
                val totalAmount: Double = etTotalAmount.text.toString().toDoubleOrNull() ?: 0.0
                val customTipPercentage = s.toString().toIntOrNull() ?: 0

                val tipAmount = calculadoraUtils.calcularPropina(totalAmount, customTipPercentage)
                val totalWithTip = calculadoraUtils.calcularTotalConPropina(totalAmount, tipAmount)

                tvTipAmount.text = getString(R.string.label_tip_amount_formatted, tipAmount)
                tvTotalAmount.text = getString(R.string.label_total_amount_formatted, totalWithTip)
            }

            override fun afterTextChanged(s: Editable?) {}
        }

        // Set initial values
        tvTipAmount.text = getString(R.string.label_tip_amount_formatted, 0.0)
        tvTotalAmount.text = getString(R.string.label_total_amount_formatted, 0.0)

        etTotalAmount.requestFocus()

        rgTipPercentage.setOnCheckedChangeListener { _, checkedId ->
            val totalAmount: Double = etTotalAmount.text.toString().toDoubleOrNull() ?: 0.0
            etCustomTip.removeTextChangedListener(customTipWatcher)

            if (checkedId == R.id.rb_custom_tip_percentage) {
                rbCustomTip.text = ""
                etCustomTip.visibility = EditText.VISIBLE
                etCustomTip.requestFocus()
                etCustomTip.addTextChangedListener(customTipWatcher)
            } else {
                etCustomTip.text.clear()
                etCustomTip.visibility = EditText.GONE
                tvCustomTipPercentage.visibility = TextView.GONE
                rbCustomTip.text = getString(R.string.rb_custom_tip_percentage)

                val tipPercentage = when (checkedId) {
                    R.id.rb_10_percent -> 10
                    R.id.rb_15_percent -> 15
                    R.id.rb_20_percent -> 20
                    else -> 0
                }

                val tipAmount = calculadoraUtils.calcularPropina(totalAmount, tipPercentage)
                val totalWithTip = calculadoraUtils.calcularTotalConPropina(totalAmount, tipAmount)

                tvTipAmount.text = getString(R.string.label_tip_amount_formatted, tipAmount)
                tvTotalAmount.text = getString(R.string.label_total_amount_formatted, totalWithTip)
            }
        }

        btnReset.setOnClickListener {
            etCustomTip.removeTextChangedListener(customTipWatcher)
            etTotalAmount.text.clear()
            rgTipPercentage.clearCheck()
            etCustomTip.text.clear()
            etCustomTip.visibility = EditText.GONE
            tvCustomTipPercentage.visibility = TextView.GONE
            rbCustomTip.text = getString(R.string.rb_custom_tip_percentage)
            tvTipAmount.text = getString(R.string.label_tip_amount_formatted, 0.0)
            tvTotalAmount.text = getString(R.string.label_total_amount_formatted, 0.0)
        }
    }

}
