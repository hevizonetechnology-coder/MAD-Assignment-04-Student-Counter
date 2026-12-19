package com.mudassar.studentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etSection;
    private Button btnSave;
    private Button btnView;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etSection = findViewById(R.id.etSection);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(v -> saveStudent());
        btnView.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, StudentListActivity.class)));
    }

    private void saveStudent() {
        final String name = etName.getText().toString().trim();
        final String section = etSection.getText().toString().trim();

        if (name.isEmpty()) {
            etName.setError(getString(R.string.err_name));
            etName.requestFocus();
            return;
        }
        if (section.isEmpty()) {
            etSection.setError(getString(R.string.err_section));
            etSection.requestFocus();
            return;
        }

        btnSave.setEnabled(false);

        final DocumentReference counterRef = db.collection("counters").document("students");

        db.runTransaction(transaction -> {
            DocumentSnapshot counterDoc = transaction.get(counterRef);

            long number = 1;
            Long saved = counterDoc.getLong("next");
            if (saved != null) {
                number = saved;
            }

            String docId = String.format(Locale.US, "Student-%02d", number);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);
            student.put("number", number);

            Map<String, Object> counter = new HashMap<>();
            counter.put("next", number + 1);

            transaction.set(db.collection("students").document(docId), student);
            transaction.set(counterRef, counter);
            return docId;
        }).addOnSuccessListener(docId -> {
            btnSave.setEnabled(true);
            etName.setText("");
            etSection.setText("");
            etName.requestFocus();
            Toast.makeText(this, getString(R.string.msg_saved, docId), Toast.LENGTH_SHORT).show();
        }).addOnFailureListener(e -> {
            btnSave.setEnabled(true);
            Toast.makeText(this, R.string.msg_save_failed, Toast.LENGTH_LONG).show();
        });
    }
}
