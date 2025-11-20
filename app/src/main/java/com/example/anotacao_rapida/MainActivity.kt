package com.example.anotacao_rapida

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.content.Context

class MainActivity : AppCompatActivity() {

    private lateinit var etAnotacao: EditText
    private val PREFS_NAME = "br.edu.iftm.blocodenotas"
    private val KEY_ANOTACAO = "anotacao_rapida"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAnotacao = findViewById(R.id.etAnotacao)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val textoSalvo = prefs.getString(KEY_ANOTACAO, "") ?: ""
        etAnotacao.setText(textoSalvo)
    }

    override fun onPause() {
        super.onPause()
        salvarAnotacao()
    }

    private fun salvarAnotacao() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        editor.putString(KEY_ANOTACAO, etAnotacao.text.toString())
        editor.apply() // assíncrono
    }
}
