package com.example.menuopcoes;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuSalvar) {
            Toast.makeText(MainActivity.this, "Item de menu Salvar", Toast.LENGTH_SHORT).show();

        } else if (item.getItemId() == R.id.menuExcluir) {
            Toast.makeText(MainActivity.this, "Item de menu Excluir", Toast.LENGTH_SHORT).show();

        } else if (item.getItemId() == R.id.menuPesquisar) {
            Toast.makeText(MainActivity.this, "Item de menu Pesquisar", Toast.LENGTH_SHORT).show();

        } else {
            Toast.makeText(MainActivity.this, "Item de menu Sair", Toast.LENGTH_SHORT).show();

        }
        return super.onOptionsItemSelected(item);
    }
}