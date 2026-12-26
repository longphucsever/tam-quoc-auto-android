package com.example.tamquocauto;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView text = new TextView(this);
        text.setText("Tam Quốc Auto");
        text.setTextSize(28);
        text.setGravity(Gravity.CENTER);

        setContentView(text);
    }
}
