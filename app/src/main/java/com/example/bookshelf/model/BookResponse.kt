package com.example.bookshelf.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookResponse(
    val items: List<BookItem>?
)

@Serializable
data class BookItem(
    val id: String,
    @SerialName("volumeInfo")
    val volumeInfo: VolumeInfo?
)

@Serializable
data class VolumeInfo(
    val title: String?="Titulo desconocido",
    val authors: List<String>?=listOf("Autor desconocido"),
    @SerialName("imageLinks")
    val imageLinks: ImageLinks?
)

@Serializable
data class ImageLinks(
    val thumbnail: String?
)