package com.example.servicio_web.data.remote
import com.example.servicio_web.data.model.User
import retrofit2.http.GET


interface ApiService {

    @GET("users")
    suspend fun getUsers(): List<User>
}