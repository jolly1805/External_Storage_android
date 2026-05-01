package com.kotlin.external_storage_android;

import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.io.*;

public class MainActivity extends AppCompatActivity {

    EditText etData;
    Button btnSave, btnRead;

    String fileName = "myfile.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etData = findViewById(R.id.etData);
        btnSave = findViewById(R.id.btnSave);
        btnRead = findViewById(R.id.btnRead);

        // ================= SAVE =================
        btnSave.setOnClickListener(v -> {
            try {
                File file = new File(getExternalFilesDir(null), fileName);

                FileOutputStream fos = new FileOutputStream(file, true); // APPEND

                String data = etData.getText().toString() + "\n"; // new line

                fos.write(data.getBytes());
                fos.close();
                etData.setText("");

                Toast.makeText(this, "Data Appended", Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // ================= READ =================
        btnRead.setOnClickListener(v -> {
            try {
                File file = new File(getExternalFilesDir(null), fileName);

                FileInputStream fis = new FileInputStream(file);
                BufferedReader br = new BufferedReader(new InputStreamReader(fis));

                StringBuilder data = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    data.append(line).append("\n");
                }

                AlertDialog.Builder builder = new AlertDialog.Builder(this);

                builder.setTitle("Data")
                        .setMessage(data)
                        .setPositiveButton("Yes", null)
                        .show();

                fis.close();

            } catch (Exception e) {
                Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}