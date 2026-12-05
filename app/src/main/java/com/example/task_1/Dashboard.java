package com.example.task_1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Dashboard extends AppCompatActivity {
    SQLiteDatabase db;
    SharedPreferences sp;

    Button deleteprofile,logout,profile,category,wishlist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        sp = getSharedPreferences(ConstantSp.PREF, MODE_PRIVATE);

        db = openOrCreateDatabase(ConstantSp.DBNAME, MODE_PRIVATE, null);

        deleteprofile=findViewById(R.id.deleteprofile);

        deleteprofile.setOnClickListener(view -> {

            int result = db.delete("user", "userid = ?", new String[]{sp.getString(ConstantSp.USER_ID, "")});

            if (result > 0) {

                Toast.makeText(this, "Profile Deleted Successfully", Toast.LENGTH_SHORT).show();

                sp.edit().clear().apply();

                Intent intent = new Intent(Dashboard.this, MainActivity.class);
                startActivity(intent);
                finish();

            } else {

                Toast.makeText(this, "Profile Not Deleted", Toast.LENGTH_SHORT).show();

            }


        });
    }
}