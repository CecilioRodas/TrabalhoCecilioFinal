package com.example.trabalhocecilio

import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class NomesActivity : AppCompatActivity() {

    private lateinit var edtJogador1: EditText
    private lateinit var edtJogador2: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_nomes)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtJogador1 = findViewById(R.id.edtJogador1)
        edtJogador2 = findViewById(R.id.edtJogador2)


    }

    fun btnConfirmarOnClick(view: View) {
        //atribui nomes
        MainActivity.nomeJogador1 = edtJogador1.text.toString()
        MainActivity.nomeJogador2 = edtJogador2.text.toString()

        finish()
    }
    
}