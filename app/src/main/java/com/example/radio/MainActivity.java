package com.example.radio;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
RadioButton r1,r2;
RadioGroup rg1,rg2;

Button b1,b2;
String s1="";
String s2="";

String s3="";
String s4="";
String s5="";

String s6="";

String s7="";
TextView t1,t2 ,t3,t4;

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

        r1=findViewById(R.id.radioButton);
        r2=findViewById(R.id.radioButton2);

        rg1=findViewById(R.id.rg1);
        rg2=findViewById(R.id.rg2);

        b1=findViewById(R.id.button);
        b2=findViewById(R.id.button2);

        t1=findViewById(R.id.t1);
        t2=findViewById(R.id.textView);
        t3=findViewById(R.id.textView2);
        t4=findViewById(R.id.textView3);

        s1=t1.getText().toString();

        r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                s2=r1.getText().toString();
                r2.setChecked(false);
            }
        });
        r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                s2=r2.getText().toString();
                r1.setChecked(false);
            }
        });

        s3=t2.getText().toString();

        rg1.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                RadioButton rx=findViewById(checkedId);
                if(checkedId!=-1)
                    s4 =rx.getText().toString();

            }
        });
        s5=t3.getText().toString();
        rg2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                RadioButton rx=findViewById(checkedId);
                if(checkedId!=-1)
                    s6= rx.getText().toString();
            }
        });
        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                s7=s1+ ""+ s2+ "" +s3 + " "+ s4+ "" +s5 + " "+s6;
                t4.setText(s7);

            }
        });
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                r1.setChecked(false);
                r2.setChecked(false);
                rg1.clearCheck();
                rg2.clearCheck();


            }
        });



    }
}