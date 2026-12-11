package com.example.categz;

import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Integer> photos = new ArrayList<>();
    Button prev, next;
    int photoId;
    EditText input;
    Switch switch1;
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
        input = findViewById(R.id.editTextNumber);
        switch1 = findViewById(R.id.switch1);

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

        switch1.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                        if (b){
                            findViewById(R.id.main).setBackgroundColor(Color.parseColor("#1565c0"));
                        }
                        else{
                            findViewById(R.id.main).setBackgroundColor(Color.parseColor("#00796b"));
                        }
                    }
                }
        );
        input.addTextChangedListener(
                new TextWatcher() {
                    @Override
                    public void afterTextChanged(Editable editable) {

                    }

                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!charSequence.toString().equals("") && Integer.parseInt(charSequence.toString()) >= 1 && Integer.parseInt(charSequence.toString()) <= 4){
                            photoId = Integer.parseInt(charSequence.toString()) - 1;
                            photo.setImageResource(photos.get(photoId));
                        }
                    }
                }
        );


    }
}