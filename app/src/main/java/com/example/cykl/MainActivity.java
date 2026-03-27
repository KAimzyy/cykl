package com.example.cykl;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("aktywnosc 1","onCreate() - Aktywnosc zostala utworzona");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    @Override
    protected void onStart(){
        super.onStart();
        Log.d("aktywnosc 1","onStart() - aktywnosc jest wstrzymana");
    }
    @Override
    protected void onResume(){
        super.onResume();
        Log.d("aktywnosc 1","onResume() - aktywnosc jest wznowiona");
    }
    @Override
    protected void onPause(){
        super.onPause();
        Log.d("aktywnosc 1","onPause() - aktywnosc znika z pierwszego planu");
    }
    @Override
    protected void onStop(){
        super.onStop();
        Log.d("aktywnosc 1","onStop() - aktywnosc konczy dzialanie");
    }
    @Override
    protected void onDestroy(){
        super.onDestroy();
        Log.d("aktywnosc 1","onDestroy() - zasoby wyczyszczone");
    }
    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d("aktywnosc 1","onRestart() - Uruchomienie znowu aplikacji");
    }

}