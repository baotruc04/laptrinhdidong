package com.example.nguyenngocbaotruc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity3 extends AppCompatActivity {

    EditText editsa, editsob, editUC;
    Button btnUC, btnexit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        editsa = findViewById(R.id.editsa);
        editsob = findViewById(R.id.editsob);
        editUC = findViewById(R.id.editUC);
        btnUC = findViewById(R.id.btnUC);
        btnexit = findViewById(R.id.btnexit);

        btnUC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(editsa.getText().toString());
                int b = Integer.parseInt(editsob.getText().toString());
                int uc = gcd(a, b);
                editUC.setText(String.valueOf(uc));
            }
        });

        btnexit.setOnClickListener(v -> finish());
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
