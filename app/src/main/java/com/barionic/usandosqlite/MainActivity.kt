package com.barionic.usandosqlite

import android.content.ContentValues
import android.content.Intent
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.barionic.usandosqlite.database.DatabaseHandler
import com.barionic.usandosqlite.databinding.ActivityMainBinding
import com.barionic.usandosqlite.entity.Cadastro
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var banco: DatabaseHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        banco = DatabaseHandler.getInstance(this)

        if (intent.getIntExtra("id", 0) != 0){ //ta vindo da tela de Editar
            binding.etCod.setText(intent.getIntExtra("id", 0).toString())
            binding.etNome.setText(intent.getStringExtra("nome" ))
            binding.etTelefone.setText(intent.getStringExtra("telefone", ))
        } else{ //nova inclusão
            binding.btExcluir.visibility = View.GONE
            binding.btPesquisar.visibility = View.GONE
        }


        binding.btAlterar.setOnClickListener {
            btAlterarOnClick()
        }

        binding.btExcluir.setOnClickListener {
            btExcluirOnClick()
        }

        binding.btPesquisar.setOnClickListener {
            btPesquisarOnClick()
        }

//        binding.btListar.setOnClickListener {
//            btListarOnClick()
//        }

    }

    fun btAlterarOnClick() {
        val banco = Firebase.firestore

        val cadastro = hashMapOf(
            "nome" to binding.etNome.text.toString(),
            "telefone" to binding.etTelefone.text.toString()
        )

        banco.collection("cadastro")
            .document(binding.etCod.text.toString())
            .set(cadastro)
            .addOnSuccessListener {
                Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Erro ${e.message}", Toast.LENGTH_SHORT).show()
            }

        /* if (binding.etCod.text.toString().isEmpty()){ //inclusão de registro

            val cadastro = Cadastro(
                0,
                binding.etNome.text.toString(),
                binding.etTelefone.text.toString()
            )

            banco.incluir(cadastro)

            Toast.makeText(this, "Sucesso | Incluido", Toast.LENGTH_SHORT).show()
        } else { //alteracao de registro
            val cadastro = Cadastro(
                binding.etCod.text.toString().toInt(),
                binding.etNome.text.toString(),
                binding.etTelefone.text.toString()
            )

            banco.alterar(cadastro)

            Toast.makeText(this, "Sucesso | Editado", Toast.LENGTH_SHORT).show()

        } */

        finish()
    }

    fun btExcluirOnClick() {
        banco.excluir(binding.etCod.text.toString().toInt())

        Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()

        finish()
    }

    fun btPesquisarOnClick() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Digite o código para pesquisa:")
        val etCodPesquisa= EditText(this)

        builder.setView(etCodPesquisa)
        builder.setCancelable(false)
        builder.setNegativeButton("FECHAR", null)
        builder.setPositiveButton("PESQUISAR", { dialog, which->
            val cadastro = banco.pesquisar(etCodPesquisa.text.toString().toInt())

            if(cadastro != null){
                binding.etCod.setText(etCodPesquisa.text.toString())
                binding.etNome.setText(cadastro.nome)
                binding.etTelefone.setText(cadastro.telefone)
            } else {
                Toast.makeText(this, "Registro não Encontrado", Toast.LENGTH_SHORT).show()
            }
        })

        builder.show()
    }

}
