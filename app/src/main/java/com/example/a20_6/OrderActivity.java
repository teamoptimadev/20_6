package com.example.a20_6;

import androidx.appcompat.app.AppCompatActivity;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
public class OrderActivity extends AppCompatActivity {
    TextView res;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);
        res = findViewById(R.id.result);
        Intent intt = getIntent();
        String cakeFlavour = intt.getStringExtra("ITEM");
        String dated = intt.getStringExtra("DATE");
        String timed = intt.getStringExtra("TIME");
        res.setText("Your Order Placed Successfully."+"\nYour "+cakeFlavour+" cake will be delivered on"+dated+"\nat"+timed);
    }
}