package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.net.Uri;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private Button btnGoToCalculator;
    private Button btnDataReceived;
    private Button btnMoveWithObject;
    private Button btnDialNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnGoToCalculator = findViewById(R.id.btn_start);
        btnDataReceived = findViewById(R.id.btn_data_received);
        btnMoveWithObject = findViewById(R.id.btn_move_with_object);
        btnDialNumber = findViewById(R.id.btn_dial_number);

        btnGoToCalculator.setOnClickListener(this);
        btnDataReceived.setOnClickListener(this);
        btnMoveWithObject.setOnClickListener(this);
        btnDialNumber.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_start) {
            Intent intent = new Intent(MainActivity.this, MoveActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btn_data_received) {
            Intent intent = new Intent(MainActivity.this, MoveWithDataActivity.class);

            intent.putExtra(MoveWithDataActivity.EXTRA_NAME, "Nabila Istighfareta");
            intent.putExtra(MoveWithDataActivity.EXTRA_AGE, 20);
            intent.putExtra(MoveWithDataActivity.EXTRA_MAJOR, "RPL");
            intent.putExtra(MoveWithDataActivity.EXTRA_NIM, "2023010034");
            intent.putExtra(MoveWithDataActivity.EXTRA_EMAIL, "nistighfareta@gmail.com");
            intent.putExtra(MoveWithDataActivity.EXTRA_PHONE, "0895325610300");
            intent.putExtra(MoveWithDataActivity.EXTRA_ADDRESS, "Jepara");
            intent.putExtra(MoveWithDataActivity.EXTRA_SKILLS, "Web & Game Dev, Android");
            intent.putExtra(MoveWithDataActivity.EXTRA_HOBBY, "Gaming, Hiking");
            intent.putExtra(MoveWithDataActivity.EXTRA_MOTTO, "Never stop learning");
            startActivity(intent);

        } else if (v.getId() == R.id.btn_move_with_object) {
            Person person = new Person();
            person.setName("Nabila Istighfareta");
            person.setAge(20);
            person.setMajor("Rekayasa Perangkat Lunak");
            person.setNim("2023010034");
            person.setEmail("nistighfareta@gmail.com");
            person.setCity("Jepara");

            Intent intent = new Intent(MainActivity.this, MoveWithObjectActivity.class);
            intent.putExtra(MoveWithObjectActivity.EXTRA_PERSON, person);
            startActivity(intent);

        } else if (v.getId() == R.id.btn_dial_number) {
            String phoneNumber = "62895325610300";
            String message = "Halo Nabila!";

            Intent sendIntent = new Intent(Intent.ACTION_VIEW);

            String url = "https://api.whatsapp.com/send?phone=" + phoneNumber + "&text=" + Uri.encode(message);

            sendIntent.setData(Uri.parse(url));

            // Mulai Activity
            startActivity(sendIntent);
        }
    }
}


