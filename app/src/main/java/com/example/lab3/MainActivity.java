package com.example.lab3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}

public static void main(String[] args) {

    Note noteA = new Note();

    noteA.content = "Entertainment";
    noteA.title = "Sirasak";
    noteA.createdDate = ("19 august");
    noteA.getSummary();




}

public static void main(String[] args) {

    User userA = new User();

    userA.age = 20;
    userA.sex = "male";
    userA.Skincolor = "TannedSkin";
    userA.DriveACar();
    userA.speak();
    userA.travel();
}