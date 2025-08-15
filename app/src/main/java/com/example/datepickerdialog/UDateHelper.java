package com.example.datepickerdialog;

import android.app.Activity;
import android.app.DatePickerDialog;

import java.util.Calendar;

public class UDateHelper {

    public static void openDatePicker(Activity activity, DatePickerDialog.OnDateSetListener listener, int year, int month, int day) {
        show(activity, listener, year, month - 1, day);
    }

    public static void openDatePicker(Activity activity, DatePickerDialog.OnDateSetListener listener) {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        show(activity, listener, year, month, day);
    }

    private static void show(Activity activity, DatePickerDialog.OnDateSetListener listener, int year, int month, int day) {
        new DatePickerDialog(activity, listener, year, month, day).show();
    }
}
