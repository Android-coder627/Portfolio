package com.example.harportfolio;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private MaterialButton btnAbout, btnSkills, btnProjects, btnContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnAbout = findViewById(R.id.btnAbout);
        btnSkills = findViewById(R.id.btnSkills);
        btnProjects = findViewById(R.id.btnProjects);
        btnContact = findViewById(R.id.btnContact);

        btnAbout.setOnClickListener(v -> openActivity(AboutActivity.class));
        btnSkills.setOnClickListener(v -> openActivity(SkillsActivity.class));
        btnProjects.setOnClickListener(v -> openActivity(ProjectsActivity.class));
        btnContact.setOnClickListener(v -> openActivity(ContactActivity.class));
    }

    private void openActivity(Class<?> cls) {
        Intent i = new Intent(MainActivity.this, cls);
        startActivity(i);
    }
}