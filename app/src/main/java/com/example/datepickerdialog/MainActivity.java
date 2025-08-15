package com.example.datepickerdialog;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UDateHelper.openDatePicker(this, (view, year, month, dayOfMonth) ->
                Toast.makeText(MainActivity.this,
                        "You Picked " + year + "/" + (month + 1) + "/" + dayOfMonth,
                        Toast.LENGTH_SHORT).show());
    }
}