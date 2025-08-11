package com.example.cleanarchretrofit.network

import com.example.cleanarchretrofit.model.ResponeUser
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/users")
    suspend fun getListUsers(@Query("page") page: String): Response<ResponeUser>
}