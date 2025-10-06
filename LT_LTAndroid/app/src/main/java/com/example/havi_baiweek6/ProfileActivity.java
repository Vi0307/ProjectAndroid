package com.example.havi_baiweek6;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        TextView btnBack = findViewById(R.id.btnBack);
        TextView btnSetting = findViewById(R.id.btnSetting);
        TextView txtName = findViewById(R.id.txtProfileName);
        TextView txtEmail = findViewById(R.id.txtEmail);
        TextView txtPhone = findViewById(R.id.txtPhone);
        TextView txtSkype = findViewById(R.id.txtSkype);
        TextView txtWeb = findViewById(R.id.txtWeb);
        TextView txtFollowers = findViewById(R.id.txtFollowers);
        TextView txtFollowing = findViewById(R.id.txtFollowing);
        ImageView imgAvatar = findViewById(R.id.imgAvatar);

        // Gán dữ liệu sẵn (demo)
        txtName.setText("Trần Diệu Hà Vi");
        txtEmail.setText("📧 Email: vitran@example.com");
        txtPhone.setText("📞 Phone: +84 123 456 789");
        txtSkype.setText("💬 Skype: tranviee007");
        txtWeb.setText("🌐 Web: tranhavi.dev");
        txtFollowers.setText("125k Followers");
        txtFollowing.setText("250 Following");

        // Xử lý Back → quay về Login
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // Xử lý Setting → cũng quay về Login
        btnSetting.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
