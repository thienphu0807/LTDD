package com.example.uth_smarttask

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onGoogleSignInClick: () -> Unit,
    loading: Boolean
) {
    Surface(Modifier.fillMaxSize()) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {  Image(
            painter = painterResource(id = R.drawable.logotruong),
            contentDescription = "App Logo",
            modifier = Modifier
                .width(102.37.dp)
                .height(70.dp)
                .padding(bottom = 24.dp)
        )
            // Nếu chưa có ảnh, có thể comment 2 dòng dưới:
            // Image(painterResource(id = R.drawable.uth_logo), contentDescription = null, modifier = Modifier.size(120.dp))
            Spacer(Modifier.height(8.dp))
            Text("SmartTasks", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("Ready to explore? Log in to get started.")

            Spacer(Modifier.height(24.dp))
            if (loading) {
                CircularProgressIndicator()
            } else {
                Button(onClick = onGoogleSignInClick, enabled = !loading, modifier = Modifier.fillMaxWidth()) {
                    Text("SIGN IN WITH GOOGLE")
                }
            }
        }
    }
}
