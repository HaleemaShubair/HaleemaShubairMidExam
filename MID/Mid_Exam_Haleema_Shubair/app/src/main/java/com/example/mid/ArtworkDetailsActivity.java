package com.example.mid;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ArtworkDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "ARTWORK_TITLE";
    public static final String EXTRA_ARTIST = "ARTIST_NAME";
    public static final String EXTRA_YEAR = "CREATION_YEAR";
    public static final String EXTRA_IMAGE_RES_ID = "IMAGE_RES_ID";
    public static final String EXTRA_WEBSITE_URL = "WEBSITE_URL";

    private String websiteUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_artwork_details);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_details), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imageArtwork = findViewById(R.id.detail_image_artwork);
        TextView textTitle = findViewById(R.id.detail_text_title);
        TextView textArtist = findViewById(R.id.detail_text_artist);
        TextView textYear = findViewById(R.id.detail_text_year);
        Button buttonVisitWebsite = findViewById(R.id.button_visit_website);
        Button buttonBack = findViewById(R.id.button_back);

        Intent intent = getIntent();
        if (intent != null) {
            String title = intent.getStringExtra(EXTRA_TITLE);
            String artist = intent.getStringExtra(EXTRA_ARTIST);
            String year = intent.getStringExtra(EXTRA_YEAR);
            int imageResId = intent.getIntExtra(EXTRA_IMAGE_RES_ID, 0);
            websiteUrl = intent.getStringExtra(EXTRA_WEBSITE_URL);

            if (title != null) {
                textTitle.setText(title);
            }
            if (artist != null) {
                textArtist.setText(getString(R.string.artist_format, artist));
            }
            if (year != null) {
                textYear.setText(getString(R.string.year_format, year));
            }
            if (imageResId != 0) {
                imageArtwork.setImageResource(imageResId);
            }
        }

        // Implicit Intent to visit website
        buttonVisitWebsite.setOnClickListener(v -> {
            if (websiteUrl != null && !websiteUrl.isEmpty()) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(websiteUrl));
                try {
                    startActivity(browserIntent);
                } catch (Exception e) {
                    Toast.makeText(ArtworkDetailsActivity.this, R.string.unable_to_open_browser, Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(ArtworkDetailsActivity.this, R.string.no_website_available, Toast.LENGTH_SHORT).show();
            }
        });

        // Return to main activity
        buttonBack.setOnClickListener(v -> finish());
    }
}
