package com.example.bpsufixit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AnnouncementActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_announcement);

        setupHeaderNavigation();
    }

    private void setupHeaderNavigation() {
        TextView tvHome = findViewById(R.id.tvHome);
        TextView tvReport = findViewById(R.id.tvReport);
        TextView tvAnnouncement = findViewById(R.id.tvAnnouncement);

        tvAnnouncement.setEnabled(false);
        tvAnnouncement.setAlpha(0.7f);

        tvHome.setOnClickListener(v -> {
            Intent intent = new Intent(AnnouncementActivity.this, MainActivity.class);
            startActivity(intent);
        });

        tvReport.setOnClickListener(v -> {
            Intent intent = new Intent(AnnouncementActivity.this, ReportActivity.class);
            startActivity(intent);
        });
    }
}