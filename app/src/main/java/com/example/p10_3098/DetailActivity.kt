package com.example.p10_3098

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgAvatar: ImageView = findViewById(R.id.imgAvatar)
        val tvName: TextView = findViewById(R.id.tvName)
        val tvEmail: TextView = findViewById(R.id.tvEmail)

        val name = intent.getStringExtra("USER_NAME")
        val email = intent.getStringExtra("USER_EMAIL")
        val avatarUrl = intent.getStringExtra("USER_AVATAR_URL")

        tvName.text = name
        tvEmail.text = email

        Glide.with(this)
            .load(avatarUrl)
            .into(imgAvatar)
    }
}