package com.example.uth_smarttask

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException

class MainActivity : ComponentActivity() {

    private lateinit var googleClient: GoogleSignInClient
    private lateinit var gso: GoogleSignInOptions

    // ViewModel phạm vi Activity (chuẩn nhất)
    private val authVM: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Cấu hình Google Sign-In (cần R.string.default_web_client_id)
        gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleClient = GoogleSignIn.getClient(this, gso)

        setContent {
            MaterialTheme {
                val nav = rememberNavController()

                val state = authVM.state.collectAsStateWithLifecycle().value

                // Nếu đã đăng nhập trước đó, vào thẳng Profile
                LaunchedEffect(Unit) { authVM.checkSignedIn() }

                // Lắng nghe state để điều hướng / báo lỗi
                LaunchedEffect(state) {
                    when (state) {
                        is AuthUiState.Success -> nav.navigate("profile") {
                            popUpTo("login") { inclusive = true }
                        }
                        is AuthUiState.Error -> {
                            Toast.makeText(
                                this@MainActivity,
                                state.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                        else -> Unit
                    }
                }

                NavHost(navController = nav, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onGoogleSignInClick = {
                                val intent: Intent = googleClient.signInIntent
                                signInLauncher.launch(intent)
                            },
                            loading = state is AuthUiState.Loading
                        )
                    }
                    composable("profile") {
                        val u = (state as? AuthUiState.Success)?.user
                        ProfileScreen(
                            name = u?.displayName ?: "User",
                            email = u?.email ?: "",
                            photo = u?.photoUrl,
                            onBack = {
                                authVM.signOut()
                                googleClient.signOut()
                                nav.navigate("login") {
                                    popUpTo("profile") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    // Nhận kết quả chọn tài khoản Google
    private val signInLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
            try {
                val account = task.getResult(ApiException::class.java)
                val idToken = account.idToken
                if (idToken != null) {
                    authVM.signInWithGoogleIdToken(idToken)
                } else {
                    Toast.makeText(this, "Không lấy được ID token", Toast.LENGTH_SHORT).show()
                }
            } catch (e: ApiException) {
                Log.e("GoogleSignIn", "Error: ${e.statusCode}", e)
                Toast.makeText(this, "Đăng nhập thất bại: ${e.statusCode}", Toast.LENGTH_SHORT).show()
            }
        }
}
