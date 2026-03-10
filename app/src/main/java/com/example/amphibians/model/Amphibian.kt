package com.example.amphibians.model

import com.google.gson.annotations.SerializedName

data class Amphibian(
    val name: String,
    val type: String,
    @SerializedName("description") // Matches JSON key
    val desc: String,
    @SerializedName("img_src")    // Matches JSON key
    val imgSrc: String
)