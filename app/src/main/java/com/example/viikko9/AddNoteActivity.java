package com.example.viikko9;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class AddNoteActivity extends AppCompatActivity {
    private EditText titleEdit, contentEdit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        titleEdit = findViewById(R.id.TitleEdit);
        contentEdit = findViewById(R.id.ContentEdit);
        Button addNoteButton = findViewById(R.id.AddNoteButton);
        Button mainActivityButton = findViewById(R.id.MainActivityButton);
    }

    public void saveNoteButton(View view) {
        String title = titleEdit.getText().toString();
        String content = contentEdit.getText().toString();
        if (!title.isEmpty() && !content.isEmpty()) {
            Note newNote = new Note(title, content);
            NoteStorage.getInstance().addNote(newNote);
            finish();
        }
    }

    public void switchToMainActivity(View view) {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
