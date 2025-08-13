package com.example.layout;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView helloWorld = findViewById(R.id.textViewHelloWorld);
        TextView subtitulo = findViewById(R.id.textViewSubtitulo);

        helloWorld.setText("Olá mundo");
        subtitulo.setText("Aula 3 de Mobile - Não falte mais");

    }
}
