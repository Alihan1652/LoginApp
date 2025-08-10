package com.example.loginapp;

import androidx.appcompat.app.AppCompatActivity;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText emailEdit, passwordEdit;
    Button loginButton;
    TextView titleText, subtitleText, forgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            getWindow().setStatusBarColor(Color.TRANSPARENT);
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            );
        }

        setContentView(R.layout.activity_main);

        emailEdit = findViewById(R.id.emailEdit);
        passwordEdit = findViewById(R.id.passwordEdit);
        loginButton = findViewById(R.id.loginButton);
        titleText = findViewById(R.id.titleText);
        subtitleText = findViewById(R.id.subtitleText);
        forgotPassword = findViewById(R.id.forgotPassword);

        TextWatcher tw = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void afterTextChanged(Editable s) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String e = emailEdit.getText().toString().trim();
                String p = passwordEdit.getText().toString().trim();
                if (!e.isEmpty() && !p.isEmpty()) {
                    loginButton.setBackgroundResource(R.drawable.btn_orange);
                } else {
                    loginButton.setBackgroundResource(R.drawable.bth_gray);
                }
            }
        };

        emailEdit.addTextChangedListener(tw);
        passwordEdit.addTextChangedListener(tw);

        loginButton.setOnClickListener(v -> {
            String e = emailEdit.getText().toString().trim();
            String p = passwordEdit.getText().toString().trim();

            if (e.equals("admin") && p.equals("admin")) {
                Toast.makeText(this, "Вы успешно зарегистрировались", Toast.LENGTH_SHORT).show();

                emailEdit.setVisibility(View.GONE);
                passwordEdit.setVisibility(View.GONE);
                loginButton.setVisibility(View.GONE);
                forgotPassword.setVisibility(View.GONE);
                subtitleText.setVisibility(View.GONE);

                titleText.setText("Добро пожаловать");
            } else {
                Toast.makeText(this, "Неправильный логин и пароль", Toast.LENGTH_SHORT).show();
            }
        });
    }
}