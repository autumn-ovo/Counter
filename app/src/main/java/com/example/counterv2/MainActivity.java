package com.example.counterv2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String STATE_COUNT = "counter_value";

    private int count = 0;
    private TextView countText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState != null) {
            count = savedInstanceState.getInt(STATE_COUNT, 0);
        }

        countText = findViewById(R.id.count_text);
        Button decreaseButton = findViewById(R.id.decrease_button);
        Button resetButton = findViewById(R.id.reset_button);
        Button increaseButton = findViewById(R.id.increase_button);

        decreaseButton.setOnClickListener(view -> updateCount(count - 1));
        resetButton.setOnClickListener(view -> updateCount(0));
        increaseButton.setOnClickListener(view -> updateCount(count + 1));

        renderCount();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt(STATE_COUNT, count);
        super.onSaveInstanceState(outState);
    }

    private void updateCount(int newCount) {
        count = newCount;
        renderCount();
    }

    private void renderCount() {
        countText.setText(String.valueOf(count));
    }
}
