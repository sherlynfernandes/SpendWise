package com.example.spendwise;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.widget.Button;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        Button btnBudget = findViewById(R.id.btnBudget);

        btnBudget.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, BudgetActivity.class);
            startActivity(intent);
        });
    }
}
