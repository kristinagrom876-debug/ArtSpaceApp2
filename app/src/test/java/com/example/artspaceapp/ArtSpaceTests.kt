package com.example.artspaceapp

import org.junit.Assert.assertEquals
import org.junit.Test

class ArtSpaceTests {
    @Test
    fun navigation_staysWithinGallery() {
        val model = ArtSpaceViewModel()
        model.previousArtwork()
        assertEquals(1, model.uiState.value.currentArtwork)
        repeat(3) { model.nextArtwork() }
        assertEquals(3, model.uiState.value.currentArtwork)
        model.previousArtwork()
        assertEquals("Milky Way Views", model.uiState.value.title)
    }
}
