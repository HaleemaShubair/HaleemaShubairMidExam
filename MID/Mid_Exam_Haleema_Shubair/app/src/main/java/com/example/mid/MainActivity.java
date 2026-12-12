package com.example.mid;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_CURRENT_INDEX = "KEY_CURRENT_INDEX";

    private final List<Artwork> artworkList = new ArrayList<>();
    private int currentIndex = 0;

    private TextView textCounter;
    private ImageView imageArtwork;
    private TextView textTitle;
    private TextView textArtistYear;
    private Button buttonPrevious;
    private Button buttonNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        textCounter = findViewById(R.id.text_counter);
        imageArtwork = findViewById(R.id.image_artwork);
        textTitle = findViewById(R.id.text_title);
        textArtistYear = findViewById(R.id.text_artist_year);
        buttonPrevious = findViewById(R.id.button_previous);
        buttonNext = findViewById(R.id.button_next);

        // Initialize artwork collection
        initArtworks();

        // Restore state if available
        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_CURRENT_INDEX, 0);
        }

        // Set up initial UI
        updateUI();

        // Button click listeners for navigation
        buttonPrevious.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateUI();
            }
        });

        buttonNext.setOnClickListener(v -> {
            if (currentIndex < artworkList.size() - 1) {
                currentIndex++;
                updateUI();
            }
        });


        imageArtwork.setOnClickListener(v -> openArtworkDetails());
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CURRENT_INDEX, currentIndex);
    }

    private void initArtworks() {
        artworkList.clear();
        artworkList.add(new Artwork(
                "Mona Lisa",
                "Leonardo da Vinci",
                "1503",
                R.drawable.art2,
                "https://en.wikipedia.org/wiki/Mona_Lisa"
        ));
        artworkList.add(new Artwork(
                "The Starry Night",
                "Vincent van Gogh",
                "1889",
                R.drawable.art5,
                "https://en.wikipedia.org/wiki/The_Starry_Night"
        ));
        artworkList.add(new Artwork(
                "The Scream",
                "Edvard Munch",
                "1893",
                R.drawable.art6,
                "https://en.wikipedia.org/wiki/The_Scream"
        ));
        artworkList.add(new Artwork(
                "Girl with a Pearl Earring",
                "Johannes Vermeer",
                "1665",
                R.drawable.art3,
                "https://en.wikipedia.org/wiki/Girl_with_a_Pearl_Earring"
        ));
        artworkList.add(new Artwork(
                "The Persistence of Memory",
                "Salvador Dalí",
                "1931",
                R.drawable.art4,
                "https://en.wikipedia.org/wiki/The_Persistence_of_Memory"
        ));
        artworkList.add(new Artwork(
                "The Great Wave off Kanagawa",
                "Katsushika Hokusai",
                "1831",
                R.drawable.art1,
                "https://en.wikipedia.org/wiki/The_Great_Wave_off_Kanagawa"
        ));
    }

    private void updateUI() {
        if (artworkList.isEmpty()) {
            return;
        }

        Artwork currentArtwork = artworkList.get(currentIndex);

        // Update Counter
        textCounter.setText(getString(R.string.artwork_counter_format, currentIndex + 1, artworkList.size()));

        // Update Artwork Image
        imageArtwork.setImageResource(currentArtwork.getImageResId());

        // Update Title & Artist/Year
        textTitle.setText(currentArtwork.getTitle());
        textArtistYear.setText(getString(R.string.artist_year_format, currentArtwork.getArtist(), currentArtwork.getYear()));

        // Update Button enable/disable state
        buttonPrevious.setEnabled(currentIndex > 0);
        buttonNext.setEnabled(currentIndex < artworkList.size() - 1);
    }

    private void openArtworkDetails() {
        if (artworkList.isEmpty()) {
            return;
        }

        Artwork currentArtwork = artworkList.get(currentIndex);

        Intent intent = new Intent(MainActivity.this, ArtworkDetailsActivity.class);
        intent.putExtra(ArtworkDetailsActivity.EXTRA_TITLE, currentArtwork.getTitle());
        intent.putExtra(ArtworkDetailsActivity.EXTRA_ARTIST, currentArtwork.getArtist());
        intent.putExtra(ArtworkDetailsActivity.EXTRA_YEAR, currentArtwork.getYear());
        intent.putExtra(ArtworkDetailsActivity.EXTRA_IMAGE_RES_ID, currentArtwork.getImageResId());
        intent.putExtra(ArtworkDetailsActivity.EXTRA_WEBSITE_URL, currentArtwork.getWebsiteUrl());

        startActivity(intent);
    }
}
