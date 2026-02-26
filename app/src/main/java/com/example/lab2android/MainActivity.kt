package com.example.lab2android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.lab2android.artworks

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentIndex by rememberSaveable { mutableIntStateOf(0) }
            ArtSpaceLayout(
                currentArtwork = artworks[currentIndex],
                currentIndex = currentIndex,
                onPrevious = { if (currentIndex > 0) currentIndex-- },
                onNext = { if (currentIndex < artworks.size - 1) currentIndex++ }
            )
        }
    }
}