package com.example.spendwise;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class BudgetActivity extends AppCompatActivity {

    TextView tvBudgetAllowance, tvNeeds, tvWants, tvSavings;
    Button btnBackDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        tvBudgetAllowance = findViewById(R.id.tvBudgetAllowance);
        tvNeeds = findViewById(R.id.tvNeeds);
        tvWants = findViewById(R.id.tvWants);
        tvSavings = findViewById(R.id.tvSavings);

        btnBackDashboard = findViewById(R.id.btnBackDashboard);

        double allowance = 10000;

        double needs = allowance * 50 / 100;
        double wants = allowance * 30 / 100;
        double savings = allowance * 20 / 100;

        tvBudgetAllowance.setText("₹" + allowance);
        tvNeeds.setText("₹" + needs);
        tvWants.setText("₹" + wants);
        tvSavings.setText("₹" + savings);

        btnBackDashboard.setOnClickListener(v -> {
            finish();
        });
    }
}
