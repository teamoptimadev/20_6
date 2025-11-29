package com.example.a20_6;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.Spinner;
import android.widget.TimePicker;
import java.util.Calendar;
public class MainActivity extends AppCompatActivity {
    Spinner cakeitem;
    String[] cakes = {"Vanilla","Red Velvet","Choclate","Strawberry","Butterscotch"};
    String c_flavour,datedel,timedel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cakeitem = findViewById(R.id.cakeBox);
        ArrayAdapter adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item,cakes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        cakeitem.setAdapter(adapter);
        cakeitem.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                c_flavour = parent.getItemAtPosition(position).toString();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
    public void selectDate(View v){
        Calendar c = Calendar.getInstance();
        int pYear = c.get(Calendar.YEAR);
        int pMonth = c.get(Calendar.MONTH);
        int pDate = c.get(Calendar.DATE);
        DatePickerDialog dialog = new DatePickerDialog(this,
                android.R.style.Theme_DeviceDefault_DialogWhenLarge, new
                DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        datedel = dayOfMonth+"/"+(month+1)+"/"+year;
                    }
                },pYear,pMonth,pDate);
        dialog.show();
    }
    public void selectTime(View v){
        Calendar c1 = Calendar.getInstance();
        int pHour = c1.get(Calendar.HOUR);
        int pMinute = c1.get(Calendar.MINUTE);
        TimePickerDialog tdialog = new TimePickerDialog(this,
                android.R.style.Theme_DeviceDefault_DialogWhenLarge, new
                TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                        timedel = hourOfDay+":"+minute;
                    }
                },pHour,pMinute,false);
        tdialog.show();
    }
    public void placeOrder(View v) {
        Intent in = new Intent(getApplicationContext(), OrderActivity.class);
        in.putExtra("ITEM",c_flavour);
        in.putExtra("DATE",datedel);
        in.putExtra("TIME",timedel);
        startActivity(in);
    }
}