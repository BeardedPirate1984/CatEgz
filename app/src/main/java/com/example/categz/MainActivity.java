package com.example.categz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Integer> photos = new ArrayList<>();
    Button prev, next;
    int photoId;
    ImageView photo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        photos.add(R.drawable.kot1);
        photos.add(R.drawable.kot2);
        photos.add(R.drawable.kot3);
        photos.add(R.drawable.kot4);

        photoId = 0;

        prev = findViewById(R.id.button);
        next = findViewById(R.id.button2);

        photo = findViewById(R.id.imageView);

        prev.setOnClickListener(view -> {
            if (photoId == 0){
                photoId = photos.size() - 1;
            }
            else{
                photoId--;
            }
            photo.setImageResource(photos.get(photoId));
        });
        next.setOnClickListener(view -> {
            if (photoId == photos.size() - 1){
                photoId = 0;
            }
            else{
                photoId++;
            }
            photo.setImageResource(photos.get(photoId));
        });


    }
}