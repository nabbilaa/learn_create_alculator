package com.example.calculator;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MoveWithDataActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "extra_name";
    public static final String EXTRA_NIM = "extra_nim";
    public static final String EXTRA_MAJOR = "extra_major";
    public static final String EXTRA_AGE = "extra_age";
    public static final String EXTRA_EMAIL = "extra_email";
    public static final String EXTRA_PHONE = "extra_phone";
    public static final String EXTRA_ADDRESS = "extra_address";
    public static final String EXTRA_SKILLS = "extra_skills";
    public static final String EXTRA_HOBBY = "extra_hobby";
    public static final String EXTRA_MOTTO = "extra_motto";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_move_with_data);

        TextView tvDataReceived = findViewById(R.id.tv_data_received);

        String name = getIntent().getStringExtra(EXTRA_NAME);
        String nim = getIntent().getStringExtra(EXTRA_NIM);
        String major = getIntent().getStringExtra(EXTRA_MAJOR);
        int age = getIntent().getIntExtra(EXTRA_AGE, 0);
        String email = getIntent().getStringExtra(EXTRA_EMAIL);
        String phone = getIntent().getStringExtra(EXTRA_PHONE);
        String address = getIntent().getStringExtra(EXTRA_ADDRESS);
        String skills = getIntent().getStringExtra(EXTRA_SKILLS);
        String hobby = getIntent().getStringExtra(EXTRA_HOBBY);
        String motto = getIntent().getStringExtra(EXTRA_MOTTO);

        String profile =
                "👤 Profile Developer\n\n" +
                        "Name     : " + name + "\n" +
                        "NIM      : " + nim + "\n" +
                        "Major    : " + major + "\n" +
                        "Age      : " + age + "\n\n" +
                        "📧 Email     : " + email + "\n" +
                        "📞 Phone     : " + phone + "\n" +
                        "📍 Address   : " + address + "\n\n" +
                        "💡 Skills    : " + skills + "\n" +
                        "🎯 Hobby     : " + hobby + "\n" +
                        "✨ Motto     : " + motto;

        tvDataReceived.setText(profile);
    }
}
