package com.nadhim.prak5

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var fabAddPost: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // === STORY SETUP ===
        val recyclerViewStories = findViewById<RecyclerView>(R.id.recyclerViewStories)
        recyclerViewStories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val stories = listOf(
            Story("intan_dwi", R.drawable.profile1),
            Story("minda_04", R.drawable.profile2),
            Story("rubi_community", R.drawable.profile3),
            Story("rizka", R.drawable.profile4),
            Story("amirul", R.drawable.profile5)
        )
        recyclerViewStories.adapter = StoryAdapter(stories)

        // === POST SETUP ===
        val recyclerViewPosts = findViewById<RecyclerView>(R.id.recyclerViewPosts)
        recyclerViewPosts.layoutManager = LinearLayoutManager(this)

        val posts = listOf(
            Post("intan_dwi", "Liburan ke pantai 🌊", R.drawable.beach),
            Post("minda_04", "Hari yang menyenangkan! ☀️", R.drawable.food)
        )
        recyclerViewPosts.adapter = PostAdapter(posts)

        // === FAB (Tombol +) ===
        fabAddPost = findViewById(R.id.fabAddPost)
        fabAddPost.setOnClickListener {
            showAddPostDialog()
        }
    }

    private fun showAddPostDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_post, null)
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)
        val btnTambahGambar = dialogView.findViewById<Button>(R.id.btnTambahGambar)
        val ivPreview = dialogView.findViewById<ImageView>(R.id.ivPreview)
        val btnSimpan = dialogView.findViewById<Button>(R.id.btnSimpan)

        btnTambahGambar.setOnClickListener {
            Toast.makeText(this, "Pilih gambar dari galeri (belum dihubungkan)", Toast.LENGTH_SHORT).show()
        }

        btnSimpan.setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()
            Toast.makeText(this, "Post disimpan: @$username - $caption", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
