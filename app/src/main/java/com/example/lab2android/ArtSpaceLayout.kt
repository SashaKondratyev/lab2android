package com.example.lab2android

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.example.lab2android.Artwork
import com.example.lab2android.artworks

@Composable
fun ArtSpaceLayout(
    currentArtwork: Artwork,
    currentIndex: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    if (isLandscape) {
        LandscapeLayout(
            currentArtwork = currentArtwork,
            currentIndex = currentIndex,
            onPrevious = onPrevious,
            onNext = onNext
        )
    } else {
        PortraitLayout(
            currentArtwork = currentArtwork,
            currentIndex = currentIndex,
            onPrevious = onPrevious,
            onNext = onNext
        )
    }
}

@Composable
fun PortraitLayout(
    currentArtwork: Artwork,
    currentIndex: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = currentArtwork.imageResId),
            contentDescription = stringResource(id = currentArtwork.titleResId),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        ArtworkInfo(currentArtwork)

        Spacer(modifier = Modifier.height(24.dp))

        NavigationButtons(
            currentIndex = currentIndex,
            onPrevious = onPrevious,
            onNext = onNext
        )
    }
}

@Composable
fun LandscapeLayout(
    currentArtwork: Artwork,
    currentIndex: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = currentArtwork.imageResId),
            contentDescription = stringResource(id = currentArtwork.titleResId),
            modifier = Modifier
                .weight(1f)
                .size(200.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ArtworkInfo(currentArtwork)

            Spacer(modifier = Modifier.height(16.dp))

            NavigationButtons(
                currentIndex = currentIndex,
                onPrevious = onPrevious,
                onNext = onNext
            )
        }
    }
}

@Composable
fun ArtworkInfo(artwork: Artwork) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(id = artwork.titleResId),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
        Text(
            text = "${stringResource(id = artwork.artistResId)}, ${stringResource(id = artwork.yearResId)}",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun NavigationButtons(
    currentIndex: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    // Получаем строки ДО того, как использовать их в semantics
    val previousDescription = stringResource(R.string.previous_description)
    val nextDescription = stringResource(R.string.next_description)
    val previousText = stringResource(R.string.previous)
    val nextText = stringResource(R.string.next)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onPrevious,
            enabled = currentIndex > 0,
            modifier = Modifier.semantics {
                this.contentDescription = previousDescription
            }
        ) {
            Text(text = previousText)
        }

        Button(
            onClick = onNext,
            enabled = currentIndex < artworks.size - 1,
            modifier = Modifier.semantics {
                this.contentDescription = nextDescription
            }
        ) {
            Text(text = nextText)
        }
    }
}