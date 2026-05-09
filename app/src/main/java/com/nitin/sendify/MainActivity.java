package com.nitin.sendify;

import android.telephony.SmsManager;
import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    EditText phoneEditText, messageEditText;
    Button sendButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        phoneEditText = findViewById(R.id.editTextPhone);
        messageEditText = findViewById(R.id.editTextTextMultiLine);
        sendButton = findViewById(R.id.button);

        sendButton.setOnClickListener(v -> {

            String phone = phoneEditText.getText().toString().trim();
            String message = messageEditText.getText().toString().trim();

            if(phone.isEmpty() || message.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            }else if(phone.length() < 10) {

                Toast.makeText(this,
                        "Enter valid phone number",
                        Toast.LENGTH_SHORT).show();

            } else {

                if(ContextCompat.checkSelfPermission(this,
                        Manifest.permission.SEND_SMS)
                        == PackageManager.PERMISSION_GRANTED) {

                        SmsManager smsManager = SmsManager.getDefault();

                        smsManager.sendTextMessage(
                            phone,
                            null,
                            message,
                            null,
                            null
                        );

                        Toast.makeText(this,
                            "SMS Sent Successfully",
                            Toast.LENGTH_SHORT).show();

                        phoneEditText.setText("");
                        messageEditText.setText("");
                }
                else {

                    ActivityCompat.requestPermissions(
                            this,
                            new String[]{Manifest.permission.SEND_SMS},
                            100
                    );

                }

            }

        });

    }
}