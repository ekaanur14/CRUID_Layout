package com.example.cruid_layout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etTitle, etDescription;
    private Button btnSave, btnUpdate;
    private TextView tvDisplay;
    private DatabaseHelperClass dbHelper; // Diganti dari DatabaseHelper menjadi DatabaseHelperClass

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        tvDisplay = findViewById(R.id.tvDisplay);

        // Inisialisasi menggunakan DatabaseHelperClass
        dbHelper = new DatabaseHelperClass(this);
        refreshData(); 

        // 1. CREATE (Simpan)
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();

            if (!title.isEmpty() && !desc.isEmpty()) {
                dbHelper.addTask(new Task(title, desc));
                clearInput();
                refreshData();
                Toast.makeText(this, "Tugas disimpan!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Isi semua field!", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. UPDATE (Ubah data pertama sebagai contoh)
        btnUpdate.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDescription.getText().toString().trim();

            List<Task> currentTasks = dbHelper.getAllTasks();
            if (!currentTasks.isEmpty() && !title.isEmpty() && !desc.isEmpty()) {
                Task firstTask = currentTasks.get(0); 
                firstTask.setTitle(title);
                firstTask.setDescription(desc);

                dbHelper.updateTask(firstTask);
                clearInput();
                refreshData();
                Toast.makeText(this, "Data pertama diubah!", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. DELETE (Hapus data pertama dengan klik lama pada teks)
        tvDisplay.setOnLongClickListener(v -> {
            List<Task> currentTasks = dbHelper.getAllTasks();
            if (!currentTasks.isEmpty()) {
                dbHelper.deleteTask(currentTasks.get(0).getId());
                refreshData();
                Toast.makeText(this, "Data pertama dihapus!", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }

    private void refreshData() {
        List<Task> tasks = dbHelper.getAllTasks();
        if (tasks.isEmpty()) {
            tvDisplay.setText("Belum ada data tugas.");
            return;
        }
        StringBuilder builder = new StringBuilder();
        for (Task task : tasks) {
            builder.append("ID: ").append(task.getId()).append("\n")
                    .append("Judul: ").append(task.getTitle()).append("\n")
                    .append("Deskripsi: ").append(task.getDescription()).append("\n")
                    .append("-----------------------------\n");
        }
        tvDisplay.setText(builder.toString());
    }

    private void clearInput() {
        etTitle.setText("");
        etDescription.setText("");
    }
}
