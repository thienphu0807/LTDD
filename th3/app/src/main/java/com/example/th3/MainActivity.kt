package com.example.th3

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.th3.ui.theme.Th3Theme
import android.widget.Toast
import android.widget.TextView
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val tvMyFirstApp = findViewById<TextView>(R.id.myfirstapp)
        val tvND = findViewById<TextView>(R.id.ten)
        val btNut = findViewById<Button>(R.id.nut)
        //hiển thị màn hình
        Toast.makeText(this,"${tvMyFirstApp.text}",Toast.LENGTH_SHORT).show()
        Toast.makeText(this,"${tvND.text}",Toast.LENGTH_SHORT).show()
        Toast.makeText(this,"${btNut.text}",Toast.LENGTH_SHORT).show()
        //Khi nút đc bấm
        btNut.setOnClickListener {
            tvND.text = "blao blao xin chào"
        }

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = name,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Th3Theme {
        Greeting("My First App")
    }
}
