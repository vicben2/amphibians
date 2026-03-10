package com.example.amphibians.model

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.amphibians.APIService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    val items = mutableStateListOf<Amphibian>()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://android-kotlin-fun-mars-server.appspot.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val service = retrofit.create(APIService::class.java)

    fun fetchItems() {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = service.getItems().execute()
                if (response.isSuccessful) {
                    response.body()?.let { fetchedItems ->
                        launch(Dispatchers.Main) {
                            items.clear()
                            items.addAll(fetchedItems)
                        }
                    }
                }
            } catch (e: Exception) {
                Log.e("MyTag", "Error: ${e.message}")
            }
        }
    }
}