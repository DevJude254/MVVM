package com.example.mvvm.model

import kotlinx.coroutines.delay


class UserRepository {
    suspend fun fetchUserData() : UserData {
        delay(2000)
        return UserData("Jude", 21, "500k", "Mobile Engineer");
    }
}