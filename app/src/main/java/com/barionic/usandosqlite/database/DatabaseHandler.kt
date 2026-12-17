package com.barionic.usandosqlite.database

import android.content.Context
import com.barionic.usandosqlite.entity.Cadastro
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import kotlinx.coroutines.tasks.await

class DatabaseHandler(context: Context) {

    private val banco = Firebase.firestore //Singleton
    suspend fun incluir(cadastro: Cadastro){
        val registro = hashMapOf(
            "nome" to cadastro.nome,
            "telefone" to cadastro.telefone
        )

        banco.collection("cadastro")
            .document(cadastro.id.toString())
            .set(registro)
            .await()
//            .addOnSuccessListener {
//                Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
//            }
//            .addOnFailureListener { e ->
//                Toast.makeText(this, "Erro ${e.message}", Toast.LENGTH_SHORT).show()
//            }
    }


    suspend fun alterar(cadastro: Cadastro){
        val registro = hashMapOf(
            "nome" to cadastro.nome,
            "telefone" to cadastro.telefone
        )

        banco.collection("cadastro")
            .document(cadastro.id.toString())
            .set(registro)
            .await()
    }

    suspend fun excluir(id: Int){
        banco.collection("cadastro")
            .document(id.toString())
            .delete()
            .await()
    }

    suspend fun pesquisar(id: Int): Cadastro?{
        val document = banco.collection("cadastro")
            .document(id.toString()).
            get()
            .await()

        if(document.exists()){
            val cadastro = Cadastro(
                document.id.toInt(),
                document.data?.get("nome").toString(),
                document.data?.get("telefone").toString()
            )
            return cadastro
        } else {
            return null
        }

    }

    suspend fun listar(): MutableList<Cadastro>{
        val documentos = banco.collection("cadastro")
            .get()
            .await()

        val registros = mutableListOf<Cadastro>()

        for (documento in documentos){
            val cadastro = Cadastro(
                documento.id.toInt(),
                documento.data?.get("nome").toString(),
                documento.data?.get("telefone").toString()
            )
            registros.add(cadastro)
        }
        return registros
    }

    suspend fun search(nome: String): MutableList<Cadastro> {
        val registros = mutableListOf<Cadastro>()

        val documentos = banco.collection("cadastro")
            .whereGreaterThanOrEqualTo("nome", nome)
            .get()
            .await()

        for (documento in documentos){
            val cadastro = Cadastro(
                documento.id.toInt(),
                documento.data?.get("nome").toString(),
                documento.data?.get("telefone").toString()
            )
            registros.add(cadastro)
        }
        return registros
    }

}