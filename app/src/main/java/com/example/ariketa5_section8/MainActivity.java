package com.example.ariketa5_section8;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView list = findViewById(R.id.recycler_view_project);

        Project[] projects = {
                new Project("Getting started", "First project", R.drawable.helloworld_svg),
                new Project("Vin Quote", "Small changes", R.drawable.tu_primer_programa_en_java_hello_world),
                new Project("BMI Calculator", "A life working BMI calculator", R.drawable.bmi),
                new Project("Inches Converter", "Inches to meters", R.drawable.inches),
                new Project("The Hungry Developer ", "Last project", R.drawable.developer)
        };

        ProjectsAdapter adapter = new ProjectsAdapter(projects);
        list.setAdapter(adapter);
    }
}