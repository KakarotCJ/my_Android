package com.example.myapplication;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;


public class MainActivity2 extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageButton buttonLayout;
    NavigationView navigationView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activty_main2);

        drawerLayout = findViewById(R.id.drawerLayout_1);
        buttonLayout = findViewById(R.id.buttonLayout_1);
        navigationView = findViewById(R.id.navigationView);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

       buttonLayout.setOnClickListener(view -> drawerLayout.openDrawer(GravityCompat.START));


       View headerView = navigationView.getHeaderView(0);
       ImageButton userImage = headerView.findViewById(R.id.userImage);
        TextView textUsername = headerView.findViewById(R.id.textUserView);

        userImage.setOnClickListener(view -> Toast.makeText(MainActivity2.this, "User Image Clicked", Toast.LENGTH_SHORT).show());

       navigationView.setNavigationItemSelectedListener(item -> {

           int itemId = item.getItemId();

           if (itemId == R.id.navDashbord) {
               Toast.makeText(MainActivity2.this, "Dashboard Clicked", Toast.LENGTH_SHORT).show();
           } else if (itemId == R.id.navprofile) {
               Toast.makeText(MainActivity2.this, "Profile Clicked", Toast.LENGTH_SHORT).show();
           } else if (itemId == R.id.navDoctor) {
               Toast.makeText(MainActivity2.this, "Doctor Clicked", Toast.LENGTH_SHORT).show();
           } else if (itemId == R.id.navSettings) {
               Toast.makeText(MainActivity2.this, "Settings Clicked", Toast.LENGTH_SHORT).show();
           } else if (itemId == R.id.navHelp) {
               Toast.makeText(MainActivity2.this, "Help Clicked", Toast.LENGTH_SHORT).show();
           } else if (itemId == R.id.navLogout) {
               Toast.makeText(MainActivity2.this, "Logout Clicked", Toast.LENGTH_SHORT).show();
           }

           drawerLayout.closeDrawers();
           return true;
       });
    }
}
