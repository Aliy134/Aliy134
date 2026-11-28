package com.alinbu.wiplaybot;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 50, 35, 35);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(20, 25, 35));

        TextView title = new TextView(this);
        title.setText("WiPlay Reversi Bot");
        title.setTextSize(27);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Bot hozircha ishga tushmagan");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        Button start = new Button(this);
        start.setText("BOTNI ISHGA TUSHIRISH");

        start.setOnClickListener(v ->
            status.setText("Bot tayyorlanmoqda...")
        );

        layout.addView(title);
        layout.addView(status);
        layout.addView(start);

        setContentView(layout);
    }
}
