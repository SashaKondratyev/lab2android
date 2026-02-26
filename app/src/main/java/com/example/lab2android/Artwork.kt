package com.example.lab2android

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @StringRes val titleResId: Int,
    @StringRes val artistResId: Int,
    @StringRes val yearResId: Int,
    @DrawableRes val imageResId: Int
)

val artworks = listOf(
    // 1. Мона Лиза
    Artwork(
        titleResId = R.string.title_mona_lisa,
        artistResId = R.string.artist_leonardo,
        yearResId = R.string.year_1503,
        imageResId = R.drawable.art1
    ),
    // 2. Звездная ночь
    Artwork(
        titleResId = R.string.title_starry_night,
        artistResId = R.string.artist_van_gogh,
        yearResId = R.string.year_1889,
        imageResId = R.drawable.art2
    ),
    // 3. Крик
    Artwork(
        titleResId = R.string.title_the_scream,
        artistResId = R.string.artist_munch,
        yearResId = R.string.year_1893,
        imageResId = R.drawable.art3
    ),
    // 4. Утро в сосновом лесу
    Artwork(
        titleResId = R.string.title_morning_in_pine_forest,
        artistResId = R.string.artist_shishkin,
        yearResId = R.string.year_1889_2,
        imageResId = R.drawable.art4
    ),
    // 5. Девятый вал
    Artwork(
        titleResId = R.string.title_the_ninth_wave,
        artistResId = R.string.artist_aivazovsky,
        yearResId = R.string.year_1850,
        imageResId = R.drawable.art5
    )
)