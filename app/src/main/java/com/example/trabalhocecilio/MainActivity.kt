package com.example.trabalhocecilio

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var txtJogador1: TextView
    private lateinit var txtJogador2: TextView

    companion object {
        var nomeJogador1 = "Jogador 1"
        var nomeJogador2 = "Jogador 2"

        var pontosJogador1 = 0
        var pontosJogador2 = 0

        var vitoriasJogador1 = 0
        var vitoriasJogador2 = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtJogador1 = findViewById(R.id.txtJogador1)
        txtJogador2 = findViewById(R.id.txtJogador2)

        atualizarTela()
    }

    override fun onResume() {
        super.onResume()
        atualizarTela()
    }

    fun atualizarTela() {
        txtJogador1.text = "$nomeJogador1: $pontosJogador1"
        txtJogador2.text = "$nomeJogador2: $pontosJogador2"
    }

    fun somarPontosJogador1(pontos: Int) {
        pontosJogador1 += pontos
        atualizarTela()

        if (pontosJogador1 >= 12) {
            vitoriasJogador1++
            mostrarVencedor(nomeJogador1)
        }
    }

    fun somarPontosJogador2(pontos: Int) {
        pontosJogador2 += pontos
        atualizarTela()

        if (pontosJogador2 >= 12) {
            vitoriasJogador2++
            mostrarVencedor(nomeJogador2)
        }
    }

    fun mostrarVencedor(nome: String) {
        AlertDialog.Builder(this)
            .setTitle("Fim da partida")
            .setMessage("$nome ganhou a partida!")
            .setPositiveButton("OK") { dialog, which ->
                pontosJogador1 = 0
                pontosJogador2 = 0
                atualizarTela()
            }
            .show()
    }

    fun btnJ1Mais1OnClick(view: View) {
        somarPontosJogador1(1)
    }

    fun btnJ1Mais3OnClick(view: View) {
        somarPontosJogador1(3)
    }

    fun btnJ1Mais6OnClick(view: View) {
        somarPontosJogador1(6)
    }

    fun btnJ1Mais9OnClick(view: View) {
        somarPontosJogador1(9)
    }

    fun btnJ1Mais12OnClick(view: View) {
        somarPontosJogador1(12)
    }

    fun btnJ2Mais1OnClick(view: View) {
        somarPontosJogador2(1)
    }

    fun btnJ2Mais3OnClick(view: View) {
        somarPontosJogador2(3)
    }

    fun btnJ2Mais6OnClick(view: View) {
        somarPontosJogador2(6)
    }

    fun btnJ2Mais9OnClick(view: View) {
        somarPontosJogador2(9)
    }

    fun btnJ2Mais12OnClick(view: View) {
        somarPontosJogador2(12)
    }

    fun btnHistoricoOnClick(view: View) {
        val intent = Intent(this, HistoricoActivity::class.java)
        intent.putExtra("NOME_J1", nomeJogador1)
        intent.putExtra("VITORIAS_J1", vitoriasJogador1)
        intent.putExtra("NOME_J2", nomeJogador2)
        intent.putExtra("VITORIAS_J2", vitoriasJogador2)
        startActivity(intent)
    }

    fun btnInformarNomesOnClick(view: View) {
        val intent = Intent(this, NomesActivity::class.java)
        startActivity(intent)
    }

    fun btnZerarHistoricoOnClick(view: View) {
        pontosJogador1 = 0
        pontosJogador2 = 0
        vitoriasJogador1 = 0
        vitoriasJogador2 = 0
        nomeJogador1 = "Jogador 1"
        nomeJogador2 = "Jogador 2"

        atualizarTela()

        Toast.makeText(this, "Histórico zerado com sucesso!", Toast.LENGTH_SHORT).show()
    }

}