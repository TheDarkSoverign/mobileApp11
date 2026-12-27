package com.example.mobileapp11;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    private CameraManager cameraManager;
    private String cameraId;
    private boolean hasFlash;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SwitchCompat switchFlashlight = findViewById(R.id.switchFlashlight);

        // Проверяем наличие вспышки на устройстве
        hasFlash = getApplicationContext().getPackageManager()
                .hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH);

        if (hasFlash) {
            cameraManager = (CameraManager) getSystemService(Context.CAMERA_SERVICE);
            try {
                if (cameraManager != null) {
                    cameraId = cameraManager.getCameraIdList()[0];
                }
            } catch (CameraAccessException e) {
                e.printStackTrace();
            }
        } else {
            Toast.makeText(this, "У камеры нет вспышки", Toast.LENGTH_SHORT).show();
        }

        // Обработка переключения тумблера фонарика
        switchFlashlight.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (!hasFlash || cameraId == null) {
                Toast.makeText(this, "Вспышка недоступна", Toast.LENGTH_SHORT).show();
                buttonView.setChecked(false);
                return;
            }
            try {
                cameraManager.setTorchMode(cameraId, isChecked);
                if (isChecked) {
                    Toast.makeText(this, "Фонарик включен", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Фонарик выключен", Toast.LENGTH_SHORT).show();
                }
            } catch (CameraAccessException e) {
                e.printStackTrace();
            }
        });
    }

    // 1. Телефон (Слайд 4)
    public void onCallClick(View view) {
        Intent myIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:+7(926)888-88-88"));
        startActivity(myIntent);
    }

    // 2. Браузер (Слайд 6)
    public void onBrowserClick(View view) {
        Intent myIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://yandex.ru"));
        startActivity(myIntent);
    }

    // 3. Электронная почта (Слайд 8)
    public void onEmailClick(View view) {
        Intent myIntent = new Intent(Intent.ACTION_SEND);
        myIntent.setType("text/*");
        myIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"marusyafm@gmail.com"});
        myIntent.putExtra(Intent.EXTRA_SUBJECT, "Вопрос о приложении");
        myIntent.putExtra(Intent.EXTRA_TEXT, "Добрый день! ...");
        startActivity(Intent.createChooser(myIntent, "Написать разработчику"));
    }

    // 4. Google Play (Слайд 9)
    public void onMarketClick(View view) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("rustore://apps.rustore.ru/app/com.vkontakte.android")));
        } catch (android.content.ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://google.com")));
        }
    }
}
