package com.example.restapiandroid

import retrofit2.Call
import retrofit2.http.GET

interface Apiservicio {
    @GET("users")
    fun getUsers(): Call<List<Usuario>>
}


