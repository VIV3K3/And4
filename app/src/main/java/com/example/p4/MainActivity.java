package com.example.p4;

import android.app.ProgressDialog;

import android.os.Bundle;

import android.os.Handler;

import android.view.ContextMenu;

import android.view.Menu;

import android.view.MenuInflater;

import android.view.MenuItem;

import android.view.View;

import android.widget.ArrayAdapter;

import android.widget.Button;

import android.widget.ListView;

import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;



public class MainActivity extends AppCompatActivity {



    ListView listView;

    Button btnAlert, btnProgress;

    String[] items = {"Android", "Java", "Kotlin", "XML", "SQLite"};



    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);



        listView = findViewById(R.id.listView);

        btnAlert = findViewById(R.id.btnAlert);

        btnProgress = findViewById(R.id.btnProgress);



        // ArrayAdapter

        ArrayAdapter<String> adapter = new ArrayAdapter<>(

                this,

                android.R.layout.simple_list_item_1,

                items

        );



        listView.setAdapter(adapter);



        // Register context menu

        registerForContextMenu(listView);



        // Alert Dialog

        btnAlert.setOnClickListener(v -> showAlertDialog());



        // Progress Dialog

        btnProgress.setOnClickListener(v -> showProgressDialog());

    }



    // ---------------- OPTIONS MENU ----------------



    @Override

    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.options_menu, menu);

        return true;

    }



    @Override

    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_settings) {

            Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show();

            return true;

        } else if (item.getItemId() == R.id.menu_about) {

            Toast.makeText(this, "About Clicked", Toast.LENGTH_SHORT).show();

            return true;

        }

        return super.onOptionsItemSelected(item);

    }



    // ---------------- CONTEXT MENU ----------------



    @Override

    public void onCreateContextMenu(ContextMenu menu, View v,

                                    ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();

        inflater.inflate(R.menu.context_menu, menu);

    }



    @Override

    public boolean onContextItemSelected(MenuItem item) {

        if (item.getItemId() == R.id.menu_edit) {

            Toast.makeText(this, "Edit Selected", Toast.LENGTH_SHORT).show();

            return true;

        } else if (item.getItemId() == R.id.menu_delete) {

            Toast.makeText(this, "Delete Selected", Toast.LENGTH_SHORT).show();

            return true;

        }

        return super.onContextItemSelected(item);

    }



    // ---------------- ALERT DIALOG ----------------



    private void showAlertDialog() {

        new AlertDialog.Builder(this)

                .setTitle("Exit Application")

                .setMessage("Are you sure you want to exit?")

                .setPositiveButton("Yes", (dialog, which) -> finish())

                .setNegativeButton("No", null)

                .show();

    }



    // ---------------- PROGRESS DIALOG ----------------



    private void showProgressDialog() {

        ProgressDialog progressDialog = new ProgressDialog(this);

        progressDialog.setMessage("Loading...");

        progressDialog.setCancelable(false);

        progressDialog.show();



        new Handler().postDelayed(() -> {

            progressDialog.dismiss();

            Toast.makeText(this, "Task Completed", Toast.LENGTH_SHORT).show();

        }, 3000);

    }

}