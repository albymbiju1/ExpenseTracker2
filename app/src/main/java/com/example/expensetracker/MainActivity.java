package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);
        dbHelper.addExpense("Test Expense", 100); // Test data

        loadExpenses();

        Button btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddExpenseActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loadExpenses() {
        ListView listView = findViewById(R.id.listView);
        ArrayList<Expense> expenses = dbHelper.getAllExpenses();
        ArrayAdapter<Expense> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, expenses);
        listView.setAdapter(adapter);

        int total = 0;
        for (Expense exp : expenses) {
            total += exp.getAmount();
        }

        TextView totalExpense = findViewById(R.id.totalExpense);
        totalExpense.setText("Total: ₹" + total);
    }
}
