package com.example.bpsufixit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        setupHeaderNavigation();
    }

    private void setupHeaderNavigation() {
        TextView tvHome = findViewById(R.id.tvHome);
        TextView tvReport = findViewById(R.id.tvReport);
        TextView tvAnnouncement = findViewById(R.id.tvAnnouncement);

        tvReport.setEnabled(false);
        tvReport.setAlpha(0.7f);

        tvHome.setOnClickListener(v -> {
            Intent intent = new Intent(ReportActivity.this, MainActivity.class);
            startActivity(intent);
        });

        tvAnnouncement.setOnClickListener(v -> {
            Intent intent = new Intent(ReportActivity.this, AnnouncementActivity.class);
            startActivity(intent);
        });
    }
}