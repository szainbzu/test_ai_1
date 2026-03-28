package com.example.test_ai_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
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
        //this is new code
        //........
        EditText etName = findViewById(R.id.et_name);
        CheckBox cbTerms = findViewById(R.id.cb_terms);
        RadioGroup rgGender = findViewById(R.id.rg_gender);
        SwitchCompat swNotifications = findViewById(R.id.sw_notifications);
        Button btnSave = findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            boolean isTermsAccepted = cbTerms.isChecked();
            boolean isNotificationsEnabled = swNotifications.isChecked();

            int selectedGenderId = rgGender.getCheckedRadioButtonId();
            String gender = "Not selected";
            if (selectedGenderId != -1) {
                RadioButton rbSelected = findViewById(selectedGenderId);
                gender = rbSelected.getText().toString();
            }

            String message = "Name: " + name + "\n" +
                    "Terms accepted: " + isTermsAccepted + "\n" +
                    "Gender: " + gender + "\n" +
                    "Notifications: " + (isNotificationsEnabled ? "On" : "Off");

            Toast.makeText(MainActivity.this, message, Toast.LENGTH_LONG).show();
        });
    }
}
