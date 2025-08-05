package com.example.learningandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickListenerAboutMeActivity(View view) {
        startActivity(new Intent(this, AboutMe.class));
    }

    public void onClickListenerSelectorActivity(View view) {
        startActivity(new Intent(this, Selector.class));
    }

    public void onClickListenerDebugSwitch(View view) {
        Switch debug_switch = view.findViewById(R.id.debug_switch);
        if (debug_switch.isChecked()) {
            startActivity(new Intent(this, LifeCycleTestingActivity.class));
            finish();
        }
    }
}