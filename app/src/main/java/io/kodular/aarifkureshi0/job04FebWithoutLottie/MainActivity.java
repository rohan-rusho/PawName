package io.kodular.aarifkureshi0.job04FebWithoutLottie;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerAnimalType;
    Button btnGenerate, btnReset, btnCopy, btnShare;
    TextView textResult;

    String[] animalTypes = {"Dog", "Cat", "Rabbit", "Bird", "Hamster", "Fish", "Horse", "Turtle"};
    String[][] petNames = {
            // Dog
            {"Buddy", "Charlie", "Max", "Bella", "Lucy", "Rocky", "Milo", "Daisy", "Cooper", "Zoe", "Leo", "Luna"},
            // Cat
            {"Luna", "Oliver", "Leo", "Milo", "Bella", "Simba", "Nala", "Cleo", "Chloe", "Willow", "Tiger", "Shadow"},
            // Rabbit
            {"Thumper", "Oreo", "Coco", "Bunbun", "Snowball", "Marshmallow", "Peanut", "Hazel", "Fluffy", "Pumpkin", "Cotton", "Honey"},
            // Bird
            {"Sunny", "Kiwi", "Sky", "Buddy", "Angel", "Mango", "Tweety", "Blue", "Peppy", "Pico", "Rio", "Pip"},
            // Hamster
            {"Nibbles", "Hammy", "Pumpkin", "Cookie", "Peanut", "Sugar", "Mocha", "Ollie", "Puff", "Gizmo", "Muffin", "Biscuit"},
            // Fish
            {"Bubbles", "Goldie", "Splash", "Coral", "Sunny", "Blue", "Finley", "Guppy", "Pearl", "Shadow", "Pumpkin", "Angel"},
            // Horse
            {"Star", "Spirit", "Thunder", "Bella", "Shadow", "Blaze", "Daisy", "Lucky", "Willow", "Storm", "Cocoa", "Majesty"},
            // Turtle
            {"Shelly", "Speedy", "Turbo", "Yoshi", "Rocky", "Tank", "Peanut", "Ninja", "Squirt", "Button", "Franklin", "Pickles"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerAnimalType = findViewById(R.id.spinnerAnimalType);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnReset = findViewById(R.id.btnReset);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        textResult = findViewById(R.id.textResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, animalTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAnimalType.setAdapter(adapter);

        btnGenerate.setOnClickListener(v -> generatePetNames());
        btnReset.setOnClickListener(v -> resetAll());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }

    private void generatePetNames() {
        int idx = spinnerAnimalType.getSelectedItemPosition();
        if (idx < 0 || idx >= petNames.length) {
            Toast.makeText(this, "Please select an animal type.", Toast.LENGTH_SHORT).show();
            return;
        }
        String[] names = petNames[idx];
        Random rnd = new Random();
        StringBuilder result = new StringBuilder();
        result.append("Animal: ").append(animalTypes[idx]).append("\n\n");
        // Randomly pick 5 names from the selected set
        int count = Math.min(5, names.length);
        boolean[] used = new boolean[names.length];
        for (int i = 0; i < count; i++) {
            int pick;
            do {
                pick = rnd.nextInt(names.length);
            } while (used[pick]);
            used[pick] = true;
            result.append(i + 1).append(". ").append(names[pick]).append("\n");
        }
        textResult.setText(result.toString());

        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void resetAll() {
        spinnerAnimalType.setSelection(0);
        textResult.setText("");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }

    private void copyResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("PawName Suggestions", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Names copied to clipboard!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Nothing to copy!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share Pet Names"));
        } else {
            Toast.makeText(this, "Nothing to share!", Toast.LENGTH_SHORT).show();
        }
    }
}