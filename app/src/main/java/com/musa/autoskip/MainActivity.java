package com.musa.autoskip;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("Musa Auto Skip");
        title.setTextSize(26);
        layout.addView(title);

        Button button = new Button(this);
        button.setText("Enable Auto Skip");
        button.setOnClickListener(v ->
            startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        );
        layout.addView(button);

        setContentView(layout);
    }
}
