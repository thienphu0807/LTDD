package com.example.uth_smarttask

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class UserUi(
    val displayName: String?,
    val email: String?,
    val photoUrl: String?
)

sealed interface AuthUiState {
    data object Idle : AuthUiState
    data object Loading : AuthUiState
    data class Success(val user: UserUi) : AuthUiState
    data class Error(val message: String) : AuthUiState
}

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()

    private val _state = MutableStateFlow<AuthUiState>(AuthUiState.Idle)
    val state: StateFlow<AuthUiState> = _state

    fun checkSignedIn() {
        val u = auth.currentUser
        if (u != null) {
            _state.value = AuthUiState.Success(
                UserUi(u.displayName, u.email, u.photoUrl?.toString())
            )
        } else _state.value = AuthUiState.Idle
    }

    fun signInWithGoogleIdToken(idToken: String) {
        _state.value = AuthUiState.Loading
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val u = auth.currentUser
                _state.value = AuthUiState.Success(
                    UserUi(u?.displayName, u?.email, u?.photoUrl?.toString())
                )
            } else {
                _state.value = AuthUiState.Error(
                    task.exception?.localizedMessage ?: "Đăng nhập thất bại"
                )
            }
        }
    }

    fun signOut() {
        auth.signOut()
        _state.value = AuthUiState.Idle
    }
}
