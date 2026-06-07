package com.example.trabalhocecilio

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HistoricoActivity : AppCompatActivity() {

    private lateinit var txtHistoricoJogador1: TextView
    private lateinit var txtHistoricoJogador2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_historico)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtHistoricoJogador1 = findViewById(R.id.txtHistoricoJogador1)
        txtHistoricoJogador2 = findViewById(R.id.txtHistoricoJogador2)

        // Recebendo os dados via Intent (como na aula)
        val nome1 = intent.getStringExtra("NOME_J1") ?: "Jogador 1"
        val vit1 = intent.getIntExtra("VITORIAS_J1", 0)
        
        val nome2 = intent.getStringExtra("NOME_J2") ?: "Jogador 2"
        val vit2 = intent.getIntExtra("VITORIAS_J2", 0)

        txtHistoricoJogador1.text = "$nome1: $vit1"
        txtHistoricoJogador2.text = "$nome2: $vit2"
    }

    fun btnVoltarOnClick(view: View) {
        finish()
    }

}