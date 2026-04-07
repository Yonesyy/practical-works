package com.example.myapplication;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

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
        ((Button)findViewById(R.id.btnSubmit)).setOnClickListener(evt -> {
            String name = ((EditText) findViewById(R.id.editFirstName)).getText().toString();
            String lastName = ((EditText) findViewById(R.id.editLastName)).getText().toString();

            Snackbar.make(findViewById(R.id.btnSubmit), name + " " + lastName, Snackbar.LENGTH_SHORT).show();
        });
    }
}