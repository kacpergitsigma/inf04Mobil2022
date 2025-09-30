package com.pt2.zadanielek4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int likeValue = 0;
    private boolean saved = false;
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

        Button likeButton = findViewById(R.id.button1);
        Button removeLikeButton = findViewById(R.id.button2);
        Button saveLikeButton = findViewById(R.id.button3);
        TextView likes = findViewById(R.id.likes);

        if (savedInstanceState != null) {
            likeValue = savedInstanceState.getInt("Likes");
            saved = savedInstanceState.getBoolean("Saved");
        }

        likeButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (saved) { return; }
                        likes.setText(likeValue + " polubień");
                    }
                });
        removeLikeButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (saved) { return; }
                        likeValue--;
                        if (likeValue < 0) {
                            likeValue = 0;
                        }
                        likes.setText(likeValue + " polubień");
                    }
                });

        saveLikeButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        saved = true;
                    }
                });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("Likes", likeValue);
        outState.putBoolean("Saved", saved);
    }
}