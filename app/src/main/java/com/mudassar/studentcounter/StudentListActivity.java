package com.mudassar.studentcounter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {

    private TextView tvStatus;
    private ListView lvStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvStatus = findViewById(R.id.tvStatus);
        lvStudents = findViewById(R.id.lvStudents);

        loadStudents();
    }

    private void loadStudents() {
        FirebaseFirestore.getInstance()
                .collection("students")
                .orderBy("number")
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        tvStatus.setText(R.string.msg_empty);
                        return;
                    }

                    List<String> rows = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : snapshot) {
                        String line = doc.getId()
                                + "\nName: " + doc.getString("name")
                                + "\nSection: " + doc.getString("section");
                        rows.add(line);
                    }

                    tvStatus.setText(rows.size() + " student(s) found");
                    lvStudents.setAdapter(new ArrayAdapter<>(this,
                            android.R.layout.simple_list_item_1, rows));
                })
                .addOnFailureListener(e -> tvStatus.setText(R.string.msg_load_failed));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
