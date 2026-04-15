package com.example.sahil_ise1;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class activity_contact_detail extends AppCompatActivity {

    TextView txtContact;
    ImageButton btnCall, btnMessage, btnWhatsapp;

    String name, phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_detail);

        txtContact = findViewById(R.id.txtContact);
        btnCall = findViewById(R.id.btnCall);
        btnMessage = findViewById(R.id.btnMessage);
        btnWhatsapp = findViewById(R.id.btnWhatsapp);

        name = getIntent().getStringExtra("name");
        phone = getIntent().getStringExtra("phone");

        txtContact.setText(name + "\n" + phone);

        // 📞 CALL
        btnCall.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_CALL);
            callIntent.setData(Uri.parse("tel:+91 9966554422" + phone));

            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.CALL_PHONE}, 2);
                return;
            }
            startActivity(callIntent);
        });

        // 💬 MESSAGE
        btnMessage.setOnClickListener(v -> {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("sms:" + phone));
            startActivity(smsIntent);
        });

        // 🟢 WHATSAPP CALL
        btnWhatsapp.setOnClickListener(v -> {
            try {
                Intent waIntent = new Intent(Intent.ACTION_VIEW);
                waIntent.setData(Uri.parse("https://wa.me/" + phone));
                startActivity(waIntent);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}