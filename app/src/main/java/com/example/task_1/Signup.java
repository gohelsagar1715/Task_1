package com.example.task_1;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signup extends AppCompatActivity {


    EditText edtName, edtEmail, edtMobile,edtPassword, edtConfirmPassword;

    Button btnSignup;
    TextView txtLogin;
    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        db =openOrCreateDatabase("Task_1.db",MODE_PRIVATE,null);
        String userTable="CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT,name VARCHAR(50),email VARCHAR(30),contact VARCHAR(10),password VARCHAR(20))";
        db.execSQL(userTable);

        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtMobile = findViewById(R.id.edtMobile);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        btnSignup = findViewById(R.id.btnSignup);
        txtLogin = findViewById(R.id.txtLogin);

        btnSignup.setOnClickListener(v -> {

            String name = edtName.getText().toString();
            String email = edtEmail.getText().toString();
            String mobile = edtMobile.getText().toString();
            String password = edtPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            if (name.isEmpty()) {
                edtName.setError("Enter your name");
                edtName.requestFocus();

            } else if (email.isEmpty()) {
                edtEmail.setError("Enter your email");
                edtEmail.requestFocus();

            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Enter valid email");
                edtEmail.requestFocus();

            } else if (!mobile.matches("[0-9]{10}")) {
                edtMobile.setError("Enter valid 10 digit mobile");
                edtMobile.requestFocus();

            } else if (password.length() < 6) {
                edtPassword.setError("Password must be 6 characters");
                edtPassword.requestFocus();

            } else if (!password.equals(confirmPassword)) {
                edtConfirmPassword.setError("Password does not match");
                edtConfirmPassword.requestFocus();
            }else {
                String checkuser = "SELECT * FROM user WHERE email='"+email+"'OR contact='"+mobile+"'";
                Cursor cursor=db.rawQuery(checkuser,null);

                if(cursor.getCount()>0){
                    Toast.makeText(this,"User Already Exists!",Toast.LENGTH_LONG).show();
                    Intent intent=new Intent(this,MainActivity.class);
                    startActivity(intent);
                }
                else {
                    String insertUser = "INSERT INTO user VALUES(NULL,'"+name+"','"+email+"','"+mobile+"','"+password+"')";
                    db.execSQL(insertUser);

                    Toast.makeText(this,"User Created Successfully!",Toast.LENGTH_LONG).show();
                    Intent intent=new Intent(this, Dashboard.class);
                    startActivity(intent);
                }
            }
        });

        txtLogin.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
    }
}



