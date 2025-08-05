package com.example.learningandroid;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Selector extends AppCompatActivity {

    private RadioGroup radioGroup;
    private TextView out;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selector);

        radioGroup = findViewById(R.id.radioGroup);
        out = findViewById(R.id.print);
    }

    public void onClickListenerConfirmButton(View view) {
        RadioButton rb = findViewById(radioGroup.getCheckedRadioButtonId());
        if (rb != null) {
            out.setText("You selected:" + rb.getText());
            View activity_view = findViewById(R.id.activity_selector);
            if (rb.getText().toString().equalsIgnoreCase("red")) {
                activity_view.setBackgroundColor(getResources().getColor(R.color.red));
            } else if (rb.getText().toString().equalsIgnoreCase("blue")) {
                activity_view.setBackgroundColor(getResources().getColor(R.color.blue));
            } else if (rb.getText().toString().equalsIgnoreCase("green")) {
                activity_view.setBackgroundColor(getResources().getColor(R.color.green));
            } else if (rb.getText().toString().equalsIgnoreCase("yellow")) {
                activity_view.setBackgroundColor(getResources().getColor(R.color.yellow));
            }
        } else {
            out.setText("No option selected.");
        }
    }

    public void onClickListenerResetButton(View view) {radioGroup.clearCheck();}
}