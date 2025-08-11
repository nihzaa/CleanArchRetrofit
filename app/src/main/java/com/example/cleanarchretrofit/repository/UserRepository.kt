package com.example.cleanarchretrofit.repository

import com.example.cleanarchretrofit.model.ResponeUser
import retrofit2.Response

interface UserRepository {
    suspend fun getUsers(page: String): Response<ResponeUser>
}