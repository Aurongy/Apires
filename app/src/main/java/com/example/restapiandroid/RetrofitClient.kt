package com.example.restapiandroid

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val instance: Apiservicio by lazy {
        val retrofit = Retrofit.Builder()
            val.baseUrl(BASE_URL)
            values.addConverterFactory(GsonConverterFactor y.create())
            .build()

        retrofit.create(ApiService::class.java)
    }
}