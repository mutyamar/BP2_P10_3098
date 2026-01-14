package com.example.p10_3098.api

import com.example.p10_3098.user.UserResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("user.json") // Endpoint untuk mengambil list user halaman 1
    fun getListUsers(): Call<UserResponse>
}
