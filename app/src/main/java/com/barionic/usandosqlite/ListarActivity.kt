package com.barionic.usandosqlite

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.barionic.usandosqlite.database.DatabaseHandler
import com.barionic.usandosqlite.databinding.ActivityListarBinding

class ListarActivity : AppCompatActivity() {

    private lateinit var binding : ActivityListarBinding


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

        montarListaInicial()

    }

    private fun montarListaInicial(){
        val registros = listOf<String>("Brasil","Argentina", "Paraguai", "Uruguai")

        val adapter = ArrayAdapter(
            this, //quem esta "mantendo" a tela
            android.R.layout.simple_list_item_1, //destino dos dados
            registros //origem dos dados
        )

        binding.lvCadastro.adapter = adapter
    }

}