package com.nexus.mobile;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    private int green = Color.rgb(0, 230, 118);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 40, 24, 24);
        layout.setBackgroundColor(Color.rgb(13, 17, 15));

        TextView title = new TextView(this);
        title.setText("NEXUS");
        title.setTextSize(34);
        title.setTextColor(green);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 30, 0, 15);

        TextView subtitle = new TextView(this);
        subtitle.setText("HARDWARE INTELLIGENCE");
        subtitle.setTextSize(13);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(subtitle);

        addSection(layout, "Hardware Info",
                "اطلاعات سخت‌افزاری گوشی");

        addSection(layout, "NEXUS AI",
                "دستیار متخصص موبایل");

        addSection(layout, "Game Lab",
                "بررسی و راهنمای بازی‌ها");

        addSection(layout, "QR Studio",
                "ساخت کد QR");

        addSection(layout, "ZIP Manager",
                "مدیریت فایل‌های فشرده");

        addSection(layout, "Settings",
                "تنظیمات و شخصی‌سازی");

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);

        setContentView(scroll);
    }

    private void addSection(LinearLayout layout,
                            String name, String description) {

        TextView item = new TextView(this);

        item.setText(name + "\n" + description);
        item.setTextSize(16);
        item.setTextColor(Color.WHITE);
        item.setPadding(20, 22, 20, 22);
        item.setBackgroundColor(Color.rgb(28, 36, 31));

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        params.setMargins(0, 20, 0, 0);

        layout.addView(item, params);
    }
}
