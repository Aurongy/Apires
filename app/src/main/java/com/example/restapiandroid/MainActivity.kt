package com.example.restapiexample

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.example.restapiandroid.Usuario
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

private val appcompat: Any

class MainActivityTest : AppCompatActivity() {

    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.textView)

        getUsersFromApi()
    }

    private fun getUsersFromApi() {
        val call = RetrofitClient.instance.getUsers()
        call.enqueue(object : Callback<List<Usuario>> {
            override fun onResponse(call: Call<List<Usuario>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    val users = response.body()
                    val result = users?.joinToString("\n") { "${it.id}: ${it.name}" }
                    textView.text = result
                } else {
                    textView.text = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<List<Usuario>>, t: Throwable) {
                textView.text = "Error de conexión: ${t.message}"
            }
        })
    }
}
