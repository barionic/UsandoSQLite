package com.barionic.usandosqlite

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.SimpleCursorAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.barionic.usandosqlite.adapter.ElementoListaAdapter
import com.barionic.usandosqlite.database.DatabaseHandler
import com.barionic.usandosqlite.databinding.ActivityListarBinding
import kotlinx.coroutines.launch

class ListarActivity : AppCompatActivity() {

    private lateinit var binding : ActivityListarBinding
    private lateinit var banco: DatabaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListarBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        banco = DatabaseHandler.getInstance(this)

        binding.btIncluir.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        binding.svFiltro.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                lifecycleScope.launch {
                    if (newText != null) {
                        val registros = banco.search(newText)
                        val adapter = ElementoListaAdapter(this@ListarActivity, registros)
                        binding.lvCadastro.adapter = adapter
                    }
                }
                return true
            }
        })

        //montarListaInicial()

        Log.i("ciclodevida", "OnCreate Executado")
    }

    private fun montarListaInicial(){
        /*
        val registros = listOf<String>("Brasil","Argentina", "Paraguai", "Uruguai") //lista estática

        val adapter = ArrayAdapter(
            this, //quem esta "mantendo" a tela
            android.R.layout.simple_list_item_1, //destino dos dados
            registros //origem dos dados
        )

        binding.lvCadastro.adapter = adapter
        */

        /*
        val registros = banco.listarCursor()

        val adapter = SimpleCursorAdapter(
            this,
            android.R.layout.simple_list_item_2,
            registros,
            arrayOf("nome", "telefone"),
            intArrayOf(android.R.id.text1,android.R.id.text2),
            0
        )

        binding.lvCadastro.adapter = adapter
        */

        val registros = banco.listar()

        val adapter = ElementoListaAdapter(this, registros)

        binding.lvCadastro.adapter= adapter
    }

    override fun onStart() {
        super.onStart()
        montarListaInicial()
        Log.i("ciclodevida", "OnStart Executado")
    }
//tudo que eu INICIO no start, FINALIZO no stop
    override fun onStop() {
        super.onStop()
        Log.i("ciclodevida", "onStop Executado")
    }

    override fun onResume() {
        super.onResume()
        Log.i("ciclodevida", "OnResume Executado")
    }
    //tudo que eu INICIO no onResume, FINALIZO no onPause
    override fun onPause() {
        super.onPause()
        Log.i("ciclodevida", "onPause Executado")
    }

    override fun onDestroy() { //tudo que eu INICIO no onCreate, FINALIZO no onDestroy
        super.onDestroy()
        Log.i("ciclodevida", "onDestroy Executado")
    }

    override fun onRestart() { //se veio no estado de stop, retome
        super.onRestart()
        Log.i("ciclodevida", "onRestart Executado")
    }

    //ROTACIONAR TELA -> (onPause+onStop+onDestroy) + (onCreate+onStart+onResume)
}