package com.example.lesson5dialogs;

import android.os.Bundle;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<Animal> animals = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        initAnimals();

        AnimalAdapter.OnAnimalClickListener clickListener = new AnimalAdapter.OnAnimalClickListener() {
            @Override
            public void onAnimalClick(Animal animal, int position) {
                Toast.makeText(getApplicationContext(),
                        "Вы выбрали: " + animal.getName(),
                        Toast.LENGTH_SHORT).show();
            }
        };

        AnimalAdapter adapter = new AnimalAdapter(this, animals, clickListener);
        recyclerView.setAdapter(adapter);
    }

    private void initAnimals() {
        animals.add(new Animal("Кот"));
        animals.add(new Animal("Собака"));
        animals.add(new Animal("Лев"));
        animals.add(new Animal("Тигр"));
        animals.add(new Animal("Слон"));
    }
}