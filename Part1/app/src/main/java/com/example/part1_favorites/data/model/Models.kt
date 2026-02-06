package com.example.par1_favorites.data.model

data class Song(
    val id : String,
    val title : String,
    val artist : String,
    val isFavorite : Boolean = false
)