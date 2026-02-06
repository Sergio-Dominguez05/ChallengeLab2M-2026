package com.example.part1_favorites.di

import com.example.part1_favorites.data.repository.MockMusicRepository
import com.example.part1_favorites.ui.viewmodel.HomeViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { MockMusicRespository() }
    viewModel {HomeViewModel(get) }
}