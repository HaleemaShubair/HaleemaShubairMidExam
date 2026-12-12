package com.example.mid;

import org.junit.Test;
import static org.junit.Assert.*;

public class ArtSpaceUnitTest {

    @Test
    public void artwork_propertiesAreCorrect() {
        Artwork artwork = new Artwork(
                "Mona Lisa",
                "Leonardo da Vinci",
                "1503",
                R.drawable.artwork_mona_lisa,
                "https://en.wikipedia.org/wiki/Mona_Lisa"
        );

        assertEquals("Mona Lisa", artwork.getTitle());
        assertEquals("Leonardo da Vinci", artwork.getArtist());
        assertEquals("1503", artwork.getYear());
        assertEquals(R.drawable.artwork_mona_lisa, artwork.getImageResId());
        assertEquals("https://en.wikipedia.org/wiki/Mona_Lisa", artwork.getWebsiteUrl());
    }

    @Test
    public void navigation_boundaryIndices() {
        int totalArtworks = 6;
        int index = 0;

        // First artwork: Previous disabled, Next enabled
        boolean canGoPrevious = index > 0;
        boolean canGoNext = index < totalArtworks - 1;
        assertFalse(canGoPrevious);
        assertTrue(canGoNext);

        // Last artwork: Previous enabled, Next disabled
        index = 5;
        canGoPrevious = index > 0;
        canGoNext = index < totalArtworks - 1;
        assertTrue(canGoPrevious);
        assertFalse(canGoNext);
    }
}
