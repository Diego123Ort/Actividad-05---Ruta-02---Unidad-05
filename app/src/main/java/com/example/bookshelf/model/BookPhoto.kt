package com.example.bookshelf.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class BookPhoto(
    val id: String,
    @SerialName("thumbnail")
    val imgSrc: String
)
