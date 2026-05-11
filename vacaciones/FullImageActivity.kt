package com.example.vacaciones

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import coil.compose.rememberAsyncImagePainter

class FullImageActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val imageUri = intent.getStringExtra("imageUri")

        setContent {

            FullImageScreen(imageUri)
        }
    }
}

@Composable
fun FullImageScreen(imageUri: String?) {

    Image(
        painter = rememberAsyncImagePainter(
            model = Uri.parse(imageUri)
        ),
        contentDescription = null,
        modifier = Modifier.fillMaxSize()
    )
}