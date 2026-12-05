package com.example.task_1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    EditText edtEmail, edtPassword;
    Button btnLogin;
    TextView txtForgot, txtSignup;
    SQLiteDatabase db;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sp = getSharedPreferences(ConstantSp.PREF, MODE_PRIVATE);

        db =openOrCreateDatabase(ConstantSp.DBNAME,MODE_PRIVATE,null);
        String userTable="CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT,name VARCHAR(50),email VARCHAR(30),contact VARCHAR(10),password VARCHAR(20))";
        db.execSQL(userTable);

        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtForgot = findViewById(R.id.txtForgot);
        txtSignup = findViewById(R.id.txtSignup);

        btnLogin.setOnClickListener(v -> {

            String email = edtEmail.getText().toString();
            String password = edtPassword.getText().toString();

            if (email.isEmpty()) {
                edtEmail.setError("Enter your email");
                edtEmail.requestFocus();

            } else if (password.isEmpty()) {
                edtPassword.setError("Enter your password");
                edtPassword.requestFocus();

            }else {

                String checkuser = "SELECT * FROM user WHERE email='"+email+"' AND password='"+password+"'";
                Cursor cursor=db.rawQuery(checkuser,null);

                if(cursor.getCount()>0){

                    while (cursor.moveToNext()){
                        sp.edit().putString(ConstantSp.USER_ID,cursor.getString(0)).commit();
                        sp.edit().putString(ConstantSp.USER_NAME,cursor.getString(1)).commit();
                        sp.edit().putString(ConstantSp.USER_EMAIL,cursor.getString(2)).commit();
                        sp.edit().putString(ConstantSp.USER_MOBILE,cursor.getString(3)).commit();
                        sp.edit().putString(ConstantSp.USER_PASSWORD,cursor.getString(4)).commit();
                    }
                    Toast.makeText(this,"Login Successfull!",Toast.LENGTH_SHORT).show();
                    Intent intent=new Intent(this, Dashboard.class);
                    startActivity(intent);
                }
                else {
                    Toast.makeText(this,"Invalid User!",Toast.LENGTH_SHORT).show();

                }

            }
        });

        txtForgot.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ForgetPassword.class);
            startActivity(intent);
        });

        txtSignup.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Signup.class);
            startActivity(intent);
        });
    }
}
