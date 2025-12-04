package com.example.jazzbookshelf.network

import com.example.jazzbookshelf.model.BookDetail
import com.example.jazzbookshelf.model.BooksResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface BooksApiService {
    @GET("v1/volumes")
    suspend fun searchBooks(
        @Query("q") query: String
    ): BooksResponse

    @GET("v1/volumes/{volumeId}")
    suspend fun getBookDetail(
        @Path("volumeId") volumeId: String
    ): BookDetail
}