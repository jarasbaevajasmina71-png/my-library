package com.example.jarasbaevajasmin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jarasbaevajasmin.data.BookDoc
import com.example.jarasbaevajasmin.data.OpenLibraryApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface BookUiState {
    object Loading : BookUiState
    data class Success(val books: List<BookDoc>) : BookUiState
    data class Error(val message: String) : BookUiState
}

class BookViewModel : ViewModel() {
    private val api = OpenLibraryApi.create()

    private val _uiState = MutableStateFlow<BookUiState>(BookUiState.Loading)
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    init {
        fetchBooks("world literature")
    }

    fun fetchBooks(query: String) {
        viewModelScope.launch {
            _uiState.value = BookUiState.Loading
            try {
                val response = api.searchBooks(query)
                _uiState.value = BookUiState.Success(response.docs)
            } catch (e: Exception) {
                _uiState.value = BookUiState.Error(e.localizedMessage ?: "Internetdan ma'lumot olishda xatolik yuz berdi")
            }
        }
    }
}
