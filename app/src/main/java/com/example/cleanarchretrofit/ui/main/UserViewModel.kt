package com.example.cleanarchretrofit.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cleanarchretrofit.model.DataItem
import com.example.cleanarchretrofit.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<DataItem>) : UserUiState()
    data class Error(val message: String) : UserUiState()
    object Empty : UserUiState()
}

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    fun loadUsers(page: String = "2") {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                val resp = withContext(Dispatchers.IO) { repository.getUsers(page) }
                if (resp.isSuccessful) {
                    val list = resp.body()?.data.orEmpty()
                    if (list.isEmpty()) _uiState.value = UserUiState.Empty
                    else _uiState.value = UserUiState.Success(list)
                } else {
                    _uiState.value = UserUiState.Error("Server: ${resp.code()} ${resp.message()}")
                }
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}