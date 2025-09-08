package com.shahid.problemsolvingpart_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
Button button;
EditText edInput;
TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById( R.id.button);
        edInput = findViewById( R.id.edInput);
        textView = findViewById( R.id.textView);
button.setOnClickListener(v -> {
    String edString = edInput.getText().toString();
    if (edString.length() > 0){
        float edfloat = Float.parseFloat(edString);
        if (edfloat % 5 == 0 && edfloat % 11 == 0){
       textView.setText("Number is divisible 5 & 11");
        }
        else {
            textView.setText("Number is not divisible by  5 & 11");
        }
    }
    else {
        Toast.makeText(this, "Please Enter a number ", Toast.LENGTH_SHORT).show();
    }
});





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}