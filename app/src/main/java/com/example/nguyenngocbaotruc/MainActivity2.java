package com.example.nguyenngocbaotruc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    EditText editsothu1, editsothu2;
    TextView txtketqua;
    Button btnbatdau, btnexit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        editsothu1 = findViewById(R.id.editsothu1);
        editsothu2 = findViewById(R.id.editsothu2);
        txtketqua = findViewById(R.id.txtketqua);
        btnbatdau = findViewById(R.id.btnbatdau);
        btnexit = findViewById(R.id.btnexit);

        btnbatdau.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int a = Integer.parseInt(editsothu1.getText().toString());
                int b = Integer.parseInt(editsothu2.getText().toString());
                if (a > b)
                    txtketqua.setText("Số lớn hơn là: " + a);
                else if (b > a)
                    txtketqua.setText("Số lớn hơn là: " + b);
                else
                    txtketqua.setText("Hai số bằng nhau");
            }
        });

        btnexit.setOnClickListener(v -> finish());
    }
}
