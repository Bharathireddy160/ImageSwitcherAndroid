package com.example.checkbox;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.ViewSwitcher;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageSwitcher imageSwitcher;
    private int[] images = {R.drawable.image1, R.drawable.image2, R.drawable.image3};
    private int currentImageIndex = 0; // Start at first image

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageSwitcher = findViewById(R.id.imageswitcher);

        // Factory for ImageSwitcher
        imageSwitcher.setFactory(new ViewSwitcher.ViewFactory() {
            @Override
            public View makeView() {
                ImageView imageView = new ImageView(MainActivity.this);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setLayoutParams(
                        new ImageSwitcher.LayoutParams(
                                ImageSwitcher.LayoutParams.MATCH_PARENT,
                                ImageSwitcher.LayoutParams.MATCH_PARENT
                        )
                );
                return imageView;
            }
        });

        // Set first image
        imageSwitcher.setImageResource(images[currentImageIndex]);

        // Animations
        imageSwitcher.setInAnimation(this, android.R.anim.fade_in);
        imageSwitcher.setOutAnimation(this, android.R.anim.fade_out);

        // Next button
        Button btnNext = findViewById(R.id.btnNext);
        btnNext.setOnClickListener(v -> {
            currentImageIndex = (currentImageIndex + 1) % images.length;
            imageSwitcher.setImageResource(images[currentImageIndex]);
            Toast.makeText(MainActivity.this,
                    (currentImageIndex + 1) + " Image Selected",
                    Toast.LENGTH_LONG).show();
        });

        // Prev button
        Button btnPrev = findViewById(R.id.btnprev);
        btnPrev.setOnClickListener(v -> {
            currentImageIndex = (currentImageIndex - 1 + images.length) % images.length;
            imageSwitcher.setImageResource(images[currentImageIndex]);
            Toast.makeText(MainActivity.this,
                    (currentImageIndex + 1) + " Image Selected",
                    Toast.LENGTH_LONG).show();
        });
    }
}
