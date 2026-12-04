package com.example.task_1;

import static java.lang.System.load;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.concurrent.SubmissionPublisher;

public class SplashScreen extends AppCompatActivity {

    ImageView splash_img;
    SharedPreferences sp;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        sp = getSharedPreferences(ConstantSp.PREF,MODE_PRIVATE);
        splash_img= findViewById(R.id.shlash_img);

        Glide.with(SplashScreen.this)
                .load(R.drawable.icon)
                .placeholder(R.mipmap.ic_launcher).into(splash_img);

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {

                if (sp.getString(ConstantSp.USER_ID, "").equals("")) {

                    Intent intent = new Intent(SplashScreen.this,MainActivity.class);
                    startActivity(intent);

                } else {
                    Intent intent = new Intent(SplashScreen.this, Dashboard.class);
                    startActivity(intent);
                }
                finish();
            }
        }, 3000);
    }
}