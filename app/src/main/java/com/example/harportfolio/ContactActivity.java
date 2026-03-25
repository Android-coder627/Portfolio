package com.example.harportfolio;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ContactActivity extends AppCompatActivity {

    EditText messageInput;
    Button btnSend;
    LinearLayout emailLayout,phoneLayout,githubLayout,linkedinLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        messageInput = findViewById(R.id.messageInput);
        btnSend = findViewById(R.id.btnSend);

        emailLayout = findViewById(R.id.emailLayout);
        phoneLayout = findViewById(R.id.phoneLayout);
        githubLayout = findViewById(R.id.githubLayout);
        linkedinLayout = findViewById(R.id.linkedinLayout);

        emailLayout.setOnClickListener(v ->{
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:harshgupta@gmail.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT,"Message from Portfolio App");
            startActivity(Intent.createChooser(intent,"Send Email"));
        });

        phoneLayout.setOnClickListener(v ->{
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+918368436627"));
            startActivity(intent);
        });

        githubLayout.setOnClickListener(v ->{
            Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse("https://github.com/harshgupta"));
            startActivity(intent);
        });

        linkedinLayout.setOnClickListener(v ->{
            Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse("https://linkedin.com/in/harshgupta"));
            startActivity(intent);
        });

        btnSend.setOnClickListener(V ->{
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:harshgupta@gmail.com"));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT,"Message from Portfolio App");
            emailIntent.putExtra(Intent.EXTRA_TEXT,messageInput.getText().toString());
            startActivity(Intent.createChooser(emailIntent,"Send Email"));
        });

    }
}