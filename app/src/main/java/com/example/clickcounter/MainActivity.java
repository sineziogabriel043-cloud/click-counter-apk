package com.example.clickcounter;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private static final String PREFS_NAME = "click_counter";
    private static final String KEY_COUNT = "count";

    private SharedPreferences prefs;
    private TextView countLabel;
    private int count;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        count = prefs.getInt(KEY_COUNT, 0);

        int padding = 48;

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(padding, padding, padding, padding);
        root.setBackgroundColor(Color.parseColor("#F5F6FA"));

        countLabel = new TextView(this);
        countLabel.setText(Integer.toString(count));
        countLabel.setTextSize(80f);
        countLabel.setTextColor(Color.parseColor("#22223B"));
        countLabel.setGravity(Gravity.CENTER);
        root.addView(countLabel, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText("cliques");
        subtitle.setTextSize(20f);
        subtitle.setTextColor(Color.parseColor("#6C6C80"));
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button addButton = new Button(this);
        addButton.setText("+ 1 CLIQUE");
        addButton.setTextSize(20f);
        addButton.setTextColor(Color.WHITE);
        addButton.setBackgroundColor(Color.parseColor("#4A4AE8"));
        LinearLayout.LayoutParams addParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        addParams.topMargin = 80;
        addButton.setOnClickListener(v -> {
            count++;
            updateCount();
        });
        root.addView(addButton, addParams);

        Button resetButton = new Button(this);
        resetButton.setText("Zerar contador");
        resetButton.setTextColor(Color.parseColor("#22223B"));
        resetButton.setBackgroundColor(Color.parseColor("#E0E0EC"));
        LinearLayout.LayoutParams resetParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        resetParams.topMargin = 24;
        resetButton.setOnClickListener(v -> {
            count = 0;
            updateCount();
        });
        root.addView(resetButton, resetParams);

        setContentView(root);
    }

    private void updateCount() {
        countLabel.setText(Integer.toString(count));
        prefs.edit().putInt(KEY_COUNT, count).apply();
    }
}
