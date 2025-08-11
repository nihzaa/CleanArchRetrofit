package com.example.cleanarchretrofit.repository

import com.example.cleanarchretrofit.network.ApiService
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository {
    override suspend fun getUsers(page: String): Response<com.example.cleanarchretrofit.model.ResponeUser> {
        return apiService.getListUsers(page)
    }
}