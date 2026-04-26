package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;



public class MainActivity extends AppCompatActivity {

    SQLiteDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = openOrCreateDatabase("app.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS users (name TEXT, age INTEGER, UNIQUE(name))");
        db.execSQL("INSERT OR IGNORE INTO users VALUES ('Tom Smith', 23), ('John Dow', 31);");
    }

    //add
    public void onAddClick(View view) {
        EditText editName = findViewById(R.id.editName);
        EditText editAge = findViewById(R.id.editAge);

        String name = editName.getText().toString();
        String ageStr = editAge.getText().toString();

        if(name.isEmpty() || ageStr.isEmpty()) return;

        int age = Integer.parseInt(ageStr);

        db.execSQL("INSERT OR IGNORE INTO users VALUES (?, ?)", new Object[]{name, age});

        editName.setText("");
        editAge.setText("");
    }

    //show
    public void onShowClick(View view) {
        Cursor query = db.rawQuery("SELECT * FROM users;", null);
        TextView textView = findViewById(R.id.textView);

        textView.setText("");

        while(query.moveToNext()){
            String name = query.getString(0);
            int age = query.getInt(1);
            textView.append("Name: " + name + " Age: " + age + "\n");
        }

        query.close();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        db.close();
    }
}