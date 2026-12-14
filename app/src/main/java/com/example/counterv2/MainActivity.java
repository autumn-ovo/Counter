package com.example.counterv2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final String STATE_FENG_YAN = "count_feng_yan";
    private static final String STATE_LI_YAO = "count_li_yao";
    private static final String STATE_LIU_XINGFU = "count_liu_xingfu";
    private static final String STATE_MA_YUE = "count_ma_yue";
    private static final String STATE_TIAN_GUIRU = "count_tian_guiru";

    private int fengYanCount;
    private int liYaoCount;
    private int liuXingfuCount;
    private int maYueCount;
    private int tianGuiruCount;

    private TextView fengYanCountText;
    private TextView liYaoCountText;
    private TextView liuXingfuCountText;
    private TextView maYueCountText;
    private TextView tianGuiruCountText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        restoreCounts(savedInstanceState);
        bindViews();
        bindCounterActions();
        renderAllCounts();
    }

    private void bindViews() {
        fengYanCountText = findViewById(R.id.feng_yan_count);
        liYaoCountText = findViewById(R.id.li_yao_count);
        liuXingfuCountText = findViewById(R.id.liu_xingfu_count);
        maYueCountText = findViewById(R.id.ma_yue_count);
        tianGuiruCountText = findViewById(R.id.tian_guiru_count);
    }

    private void bindCounterActions() {
        Button fengYanButton = findViewById(R.id.feng_yan_add);
        Button liYaoButton = findViewById(R.id.li_yao_add);
        Button liuXingfuButton = findViewById(R.id.liu_xingfu_add);
        Button maYueButton = findViewById(R.id.ma_yue_add);
        Button tianGuiruButton = findViewById(R.id.tian_guiru_add);
        Button resetAllButton = findViewById(R.id.reset_all);

        // 增加人：冯砚（组长）；增加时间：2026-12-14。点击后只增加冯砚的计数。
        fengYanButton.setOnClickListener(view -> {
            fengYanCount++;
            fengYanCountText.setText(String.valueOf(fengYanCount));
        });

        // 增加人：李尧；增加时间：2026-12-14。点击后只增加李尧的计数。
        liYaoButton.setOnClickListener(view -> {
            liYaoCount++;
            liYaoCountText.setText(String.valueOf(liYaoCount));
        });

        // 增加人：刘幸福；增加时间：2026-12-14。点击后只增加刘幸福的计数。
        liuXingfuButton.setOnClickListener(view -> {
            liuXingfuCount++;
            liuXingfuCountText.setText(String.valueOf(liuXingfuCount));
        });

        // 增加人：马悦；增加时间：2026-12-14。点击后只增加马悦的计数。
        maYueButton.setOnClickListener(view -> {
            maYueCount++;
            maYueCountText.setText(String.valueOf(maYueCount));
        });

        // 增加人：田桂如；增加时间：2026-12-14。点击后只增加田桂如的计数。
        tianGuiruButton.setOnClickListener(view -> {
            tianGuiruCount++;
            tianGuiruCountText.setText(String.valueOf(tianGuiruCount));
        });

        resetAllButton.setOnClickListener(view -> {
            fengYanCount = 0;
            liYaoCount = 0;
            liuXingfuCount = 0;
            maYueCount = 0;
            tianGuiruCount = 0;
            renderAllCounts();
        });
    }

    private void restoreCounts(Bundle savedInstanceState) {
        if (savedInstanceState == null) {
            return;
        }
        fengYanCount = savedInstanceState.getInt(STATE_FENG_YAN, 0);
        liYaoCount = savedInstanceState.getInt(STATE_LI_YAO, 0);
        liuXingfuCount = savedInstanceState.getInt(STATE_LIU_XINGFU, 0);
        maYueCount = savedInstanceState.getInt(STATE_MA_YUE, 0);
        tianGuiruCount = savedInstanceState.getInt(STATE_TIAN_GUIRU, 0);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt(STATE_FENG_YAN, fengYanCount);
        outState.putInt(STATE_LI_YAO, liYaoCount);
        outState.putInt(STATE_LIU_XINGFU, liuXingfuCount);
        outState.putInt(STATE_MA_YUE, maYueCount);
        outState.putInt(STATE_TIAN_GUIRU, tianGuiruCount);
        super.onSaveInstanceState(outState);
    }

    private void renderAllCounts() {
        fengYanCountText.setText(String.valueOf(fengYanCount));
        liYaoCountText.setText(String.valueOf(liYaoCount));
        liuXingfuCountText.setText(String.valueOf(liuXingfuCount));
        maYueCountText.setText(String.valueOf(maYueCount));
        tianGuiruCountText.setText(String.valueOf(tianGuiruCount));
    }
}
