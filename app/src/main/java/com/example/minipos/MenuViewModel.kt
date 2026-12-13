package com.example.minipos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val categories: List<Category>) : UiState()
    data class Error(val message: String) : UiState()
}

class MealRepository {
    suspend fun getCategories(): List<Category> =
        ApiClient.api.getCategories().categories
}

class MenuViewModel : ViewModel() {
    private val repository = MealRepository()
    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state

    init { load() }

    fun load() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            try {
                _state.value = UiState.Success(repository.getCategories())
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Something went wrong")
            }
        }
    }
}