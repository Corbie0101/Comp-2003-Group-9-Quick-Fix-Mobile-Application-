package com.quickphonefix.staff;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText emailInput;
    private EditText passwordInput;
    private TextView errorMessage;
    // Shared for the lifetime of the running prototype.
    private static final StaffProfile staff = new StaffProfile("staff@example.com", "QuickFix123");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect the Java code to the XML layout.
        emailInput = findViewById(R.id.email);
        passwordInput = findViewById(R.id.password);
        errorMessage = findViewById(R.id.errorMessage);
        Button loginButton = findViewById(R.id.loginButton);
        CheckBox showPassword = findViewById(R.id.showPassword);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkLogin();
            }
        });

        showPassword.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton button, boolean checked) {
                if (checked) {
                    passwordInput.setTransformationMethod(null);
                } else {
                    passwordInput.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
                passwordInput.setSelection(passwordInput.getText().length());
            }
        });
    }

    private void checkLogin() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString();
        errorMessage.setVisibility(View.GONE);

        if (staff.Locked) {
            showError("Account locked after three incorrect attempts.");
        } else if (email.isEmpty() || password.isEmpty()) {
            showError("Please enter your email and password.");
        } else if (staff.StaffLogin(email, password)) {
            // Demo credentials only. Real login will use the project's backend.
            Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, StaffDashboardActivity.class);
            intent.putExtra("staffEmail", email);
            startActivity(intent);
            finish();
        } else if (staff.Locked) {
            showError("Account locked after three incorrect attempts.");
        } else {
            showError("Incorrect email or password. Please try again.");
        }
    }

    private void showError(String message) {
        errorMessage.setText(message);
        errorMessage.setVisibility(View.VISIBLE);
    }
}
