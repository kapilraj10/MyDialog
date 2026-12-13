package com.example.mydialog;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {

        // Do NOT call super.onBackPressed() here.
        AlertDialog.Builder builder =
                new AlertDialog.Builder(MainActivity.this);

        builder.setTitle("Alert !");
        builder.setMessage("Do you want to exit ?");
        builder.setCancelable(false);

        builder.setPositiveButton("Yes",
                (DialogInterface dialog, int which) -> {
                    finish();
                });

        builder.setNegativeButton("No",
                (DialogInterface dialog, int which) -> {
                    dialog.cancel();
                });

        builder.create().show();
    }
}