package com.example.week2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.week2.ui.theme.Week2Theme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.material3.Button
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Week2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    IdentityPage(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun IdentityPage(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.foto_profil),
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Text("Lala Fadhilah Khairunisa", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Mobile Developer / 607062530006", fontSize = 18.sp,
            modifier = Modifier.background(Color.LightGray).padding(16.dp)
        )
        Text("Mahasiswi RPLA yang tertarik pada Full-Stack Development.")
        Button(onClick = { }) {
            Icon(Icons.Default.Favorite, contentDescription = null)
            Text("Say Hi!")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IdentityPreview() {
    Week2Theme {
        IdentityPage()
    }
}