package com.example.part1_favorites.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.part1_favorites.data.model.Song
import com.example.part1_favorites.data.repository.MockMusicRepository
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel (private val repository : MockMusicRepository) : ViewModel() {
    val songs : StateFlow<List<Song>> = repository.songs

    fun toggleFavorite(id : String){
        repository.toggleFavorite(id)
    }
}