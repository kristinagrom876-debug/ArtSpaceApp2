package com.example.artspaceapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ArtSpaceUiState(
    val currentArtwork: Int = 1
) {
    val imageRes: Int
    val title: String
    val artistAndYear: String

    init {
        when (currentArtwork) {
            1 -> {
                imageRes = R.drawable.artwork1
                title = "Earth from space"
                artistAndYear = "Атмосферные подборки (2020)"
            }
            2 -> {
                imageRes = R.drawable.artwork2
                title = "Milky Way Views"
                artistAndYear = "Milky Way  (2025)"
            }
            else -> {
                imageRes = R.drawable.artwork3
                title = "The Milky Way"
                artistAndYear = "by Jason Huert (2019)"
            }
        }
    }
}

class ArtSpaceViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ArtSpaceUiState())

    val uiState: StateFlow<ArtSpaceUiState> = _uiState.asStateFlow()

    fun nextArtwork() {
        if (_uiState.value.currentArtwork < 3) {
            _uiState.value = _uiState.value.copy(
                currentArtwork = _uiState.value.currentArtwork + 1
            )
        }
    }

    fun previousArtwork() {
        if (_uiState.value.currentArtwork > 1) {
            _uiState.value = _uiState.value.copy(
                currentArtwork = _uiState.value.currentArtwork - 1
            )
        }
    }
}
