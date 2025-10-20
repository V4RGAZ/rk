package com.example.rk

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class MusicListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_music_list)

        val listView = findViewById<ListView>(R.id.musicListView)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val songs = listOf(
            "Imagine Dragons – Believer",
            "The Weeknd – Blinding Lights",
            "Billie Eilish – Bad Guy",
            "Ed Sheeran – Shape of You",
            "Coldplay – Viva La Vida",
            "Eminem – Lose Yourself"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            songs
        )

        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val song = songs[position]
            Toast.makeText(this, "Вы выбрали: $song", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}