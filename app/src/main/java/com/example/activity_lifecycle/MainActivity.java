package com.example.activity_lifecycle;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.util.Log;

public class MainActivity extends AppCompatActivity {
    String tag = "Android::: ";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.d(tag, "The onCreate() event, activity is created first.");
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(tag, "The onStart() event, activity is about to become visible.");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(tag, "The onResume() event, activity has become visible.");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(tag, "The onPause() event, another activity is taking focus.");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(tag, "The onStop() event, activity is no longer visible.");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(tag, "The onRestart() event, user navigates to the activity.");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(tag, "The onDestroy() event, just before the activity is destroyed.");
    }
}
