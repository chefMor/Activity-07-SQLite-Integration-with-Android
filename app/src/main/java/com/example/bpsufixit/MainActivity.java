package com.example.bpsufixit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupHeaderNavigation();
    }

    private void setupHeaderNavigation() {
        TextView tvHome = findViewById(R.id.tvHome);
        TextView tvReport = findViewById(R.id.tvReport);
        TextView tvAnnouncement = findViewById(R.id.tvAnnouncement);

        tvHome.setEnabled(false);
        tvHome.setAlpha(0.7f);

        tvReport.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ReportActivity.class);
            startActivity(intent);
        });

        tvAnnouncement.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AnnouncementActivity.class);
            startActivity(intent);
        });
    }
}