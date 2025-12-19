package com.example.calculator;import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MoveWithObjectActivity extends AppCompatActivity {
    public static final String EXTRA_PERSON = "extra_person";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_move_with_object);
        TextView tvObject = findViewById(R.id.tv_object_received);

        Person person;
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            person = getIntent().getParcelableExtra(EXTRA_PERSON, Person.class);
        } else {
            person = getIntent().getParcelableExtra(EXTRA_PERSON);
        }

        if (person != null) {
            String text = "Name : " + person.getName()
                    + "\nAge : " + person.getAge()
                    + "\nMajor : " + person.getMajor()
                    + "\nNIM : " + person.getNim()
                    + "\nEmail : " + person.getEmail()
                    + "\nCity : " + person.getCity();
            tvObject.setText(text);
        }
    }
}
