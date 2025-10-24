package com.example.androidloginapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    private EditText editTextNewPassword;
    private EditText editTextConfirmNewPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // CORRECTED: Now references the correct XML file name.
        setContentView(R.layout.activity_reset_password);

        editTextNewPassword = findViewById(R.id.editTextNewPassword);
        editTextConfirmNewPassword = findViewById(R.id.editTextConfirmNewPassword);
        Button updateButton = findViewById(R.id.buttonUpdatePassword);

        updateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updatePassword();
            }
        });
    }

    private void updatePassword() {
        String newPassword = editTextNewPassword.getText().toString();
        String confirmPassword = editTextConfirmNewPassword.getText().toString();

        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Please fill in all password fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (newPassword.equals(confirmPassword)) {
            // In a real app, you would apply the new password here.
            Toast.makeText(this, "Password successfully reset! Please login.", Toast.LENGTH_LONG).show();
            finish(); // Close the reset password screen, returning to the login flow
        } else {
            Toast.makeText(this, "New passwords do not match.", Toast.LENGTH_SHORT).show();
        }
    }
}
