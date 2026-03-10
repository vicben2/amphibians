package com.example.amphibians

import com.example.amphibians.model.Amphibian
import retrofit2.Call
import retrofit2.http.GET

interface APIService {
    @GET("amphibians")
    fun getItems(): Call<List<Amphibian>>
}