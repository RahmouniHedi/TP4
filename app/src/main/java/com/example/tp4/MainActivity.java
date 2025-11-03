package com.example.tp4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText nb1;
    private EditText nb2;
    private TextView resultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nb1 = findViewById(R.id.nb1);
        nb2 = findViewById(R.id.nb2);
        resultat = findViewById(R.id.resultat);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void somme(View v) {
        int n1 = Integer.parseInt(nb1.getText().toString());
        int n2 = Integer.parseInt(nb2.getText().toString());
        int sum = n1 + n2;
        resultat.setText(String.valueOf(sum));
    }
    public void multiplication(View v) {
        int n1 = Integer.parseInt(nb1.getText().toString());
        int n2 = Integer.parseInt(nb2.getText().toString());
        int sum = n1 * n2;
        resultat.setText(String.valueOf(sum));
    }
    public void soustraction(View v) {
        int n1 = Integer.parseInt(nb1.getText().toString());
        int n2 = Integer.parseInt(nb2.getText().toString());
        int sum = n1 - n2;
        resultat.setText(String.valueOf(sum));
    }
    public void division(View v) {
        int n1 = Integer.parseInt(nb1.getText().toString());
        int n2 = Integer.parseInt(nb2.getText().toString());
        int sum = n1 / n2;
        resultat.setText(String.valueOf(sum));
    }
}