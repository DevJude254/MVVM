package com.example.mvvm.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm.model.UserData
import com.example.mvvm.model.UserRepository
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    val userRepository : UserRepository = UserRepository()

    private val _userData = MutableLiveData<UserData>()
    val userData : LiveData<UserData> = _userData

    private val _isloading = MutableLiveData<Boolean>(false)
    val isLoading : LiveData<Boolean> = _isloading
    fun getUserData(){
        viewModelScope.launch {
            _isloading.postValue(true)
            val userResult = userRepository.fetchUserData()
            _userData.postValue(userResult)
            _isloading.postValue(false)

        }
    }
}