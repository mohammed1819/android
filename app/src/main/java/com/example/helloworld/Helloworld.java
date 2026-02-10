package com.example.helloworld;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class Helloworld extends AppCompatActivity {

    private static final String TAG = "HelloWorld";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Log.d(TAG, "Hello World from Android (Logcat)");
        System.out.println("Hello World using System.out.println");

        finish(); // closes the activity immediately
    }
}
