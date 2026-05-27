package com.assigmentapp.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    TextView imageName;
    Button btnNext;

    int index = 0;

    // IMAGES (pic2 skipped)
    int[] images = {
            R.drawable.pic1,
            R.drawable.pic2,
            R.drawable.pic3,
            R.drawable.pic4,
            R.drawable.pic5
    };

    // NAMES (matching images)
    String[] names = {
            "JF 17 THUNDER",
            "B2 BOMBER ",
            "MIRAGE V",
            "J 10 C",
            "F 16"
                };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        imageName = findViewById(R.id.imageName);
        btnNext = findViewById(R.id.btnNext);

        // show first image
        setData();

        btnNext.setOnClickListener(v -> {

            // smooth animation (slide + fade out)
            imageView.animate()
                    .translationX(-300)
                    .alpha(0f)
                    .setDuration(200)
                    .withEndAction(() -> {

                        // move index
                        index++;

                        if (index >= images.length) {
                            index = 0;
                        }

                        // update content
                        setData();

                        // reset position for animation
                        imageView.setTranslationX(300);

                        // fade + slide in
                        imageView.animate()
                                .translationX(0)
                                .alpha(1f)
                                .setDuration(250)
                                .start();
                    })
                    .start();
        });
    }

    private void setData() {
        imageView.setImageResource(images[index]);
        imageName.setText(names[index]);
    }
}