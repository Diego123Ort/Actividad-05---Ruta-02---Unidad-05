package com.example.bookshelf.data

import com.example.bookshelf.model.BookPhoto
import com.example.bookshelf.network.BookApiService
import android.util.Log

interface BookRepository {
    suspend fun getBookPhotos(query: String): List<BookPhoto>
}

class DefaultBookRepository(
    private val bookApiService: BookApiService
) : BookRepository {
    override suspend fun getBookPhotos(query: String): List<BookPhoto> {
        val searchResponse = bookApiService.searchBooks(query)
        val items = searchResponse.items ?: emptyList()

        val bookPhotos = mutableListOf<BookPhoto>()
        for (book in items) {
            try {
                val details = bookApiService.getBookDetails(book.id)
                val imageUrl = details.volumeInfo?.imageLinks?.thumbnail?.replace("http://", "https://")

                Log.d("API", "Recibidos ${items.size} resultados")

                if (imageUrl != null) {
                    bookPhotos.add(
                        BookPhoto(
                            id = details.id,
                            imgSrc = imageUrl
                        )
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
        return bookPhotos
    }
}