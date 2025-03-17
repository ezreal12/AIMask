package com.siusiu.screenshot;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.siusiu.screenshot.test.TestAutoInputActivity;
import com.siusiu.screenshot.utils.Constants;
import com.siusiu.screenshot.utils.LogUtil;

/**
 * 앱의 메인 액티비티
 * 앱의 진입점 및 메인 인터페이스 제공
 */
public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";

    // 디버그 모드에서만 표시되는 테스트 버튼
    private Button btnTestAutoInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LogUtil.i(TAG, "MainActivity 생성됨");

        // 뷰 초기화
        initViews();

        // 디버그 모드에 따른 테스트 버튼 표시 여부 설정
        setupDebugFeatures();
    }

    /**
     * 뷰 초기화
     */
    private void initViews() {
        // 테스트 버튼 초기화
        btnTestAutoInput = findViewById(R.id.btnTestAutoInput);

        // 여기에 다른 뷰 초기화 코드 추가
    }

    /**
     * 디버그 모드 기능 설정
     */
    private void setupDebugFeatures() {
        // 디버그 모드에서만 테스트 버튼 표시
        if (Constants.DEBUG_MODE) {
            btnTestAutoInput.setVisibility(View.VISIBLE);
            btnTestAutoInput.setOnClickListener(v -> {
                LogUtil.d(TAG, "자동 입력 테스트 화면으로 이동");
                Intent intent = new Intent(MainActivity.this, TestAutoInputActivity.class);
                startActivity(intent);
            });
        } else {
            btnTestAutoInput.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        LogUtil.d(TAG, "MainActivity 화면에 표시됨");
    }

    @Override
    protected void onPause() {
        super.onPause();
        LogUtil.d(TAG, "MainActivity 일시 중지됨");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        LogUtil.d(TAG, "MainActivity 종료됨");
    }
}