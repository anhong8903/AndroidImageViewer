package com.example.imageviewer;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private ImageView imgPhoto;
    private TextView tvCaption;
    private Button btnPrev, btnNext;

    private int[] imageIds = {
            R.drawable.car,
            R.drawable.motor,
            R.drawable.bicycle,
            R.drawable.hypercar
    };

    private String[] captions = {
            "Car",
            "Motorbike",
            "Bicycle",
            "Hypercar"
    };

    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgPhoto = findViewById(R.id.imgPhoto);
        tvCaption = findViewById(R.id.tvCaption);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);

        showImage();

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex - 1 + imageIds.length) % imageIds.length;
                showImage();
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentIndex = (currentIndex + 1) % imageIds.length;
                showImage();
            }
        });
    }

    private void showImage() {
        imgPhoto.setImageResource(imageIds[currentIndex]);
        tvCaption.setText(captions[currentIndex]);
    }
}
