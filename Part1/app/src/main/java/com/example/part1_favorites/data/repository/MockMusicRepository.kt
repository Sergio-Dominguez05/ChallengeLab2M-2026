package com.example.part1_favorites.data.repository

import com.example.part1_favorites.data.model.Song
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MockMusicRepository{
    private val _songs = MustableStateFlow<List<Song>>(createInitialSongs())
    val songs : StateFlow<List<Song>> = _songs.asStateFlow()

    fun togglefavorite(id : String){
        val current = _songs.value
        val updated = current.map {song ->
            if (song.id == id){
                song.copy(isFavorite = !song.isFavorite)
            } else {
                song
            }
        }
        _songs.value = updated
    }

    private fun createInitialSongs(): List<Song>{
        return listOf(
            Song(id = "1", title = "Baby Si tu me llamas", artist = "Conejito Malo")
            Song(id = "2", title = "Hasta el suelo", artist = "Papi Yankee")
            Song(id = "3", title = "Anoche en la noche", artist = "Ozune")
            Song(id = "4", title = "No te olvido", artist = "BrySanthiago")
        )
    }
}