package com.rafael.proffy.ui.home

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.rafael.proffy.databinding.ActivityHomeBinding
import com.rafael.proffy.ui.teacherList.TeacherListActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.hide()

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.cardStudy.setOnClickListener { openTeacherList() }
        binding.cardTeach.setOnClickListener {
            Toast.makeText(this, "Em breve: Dar aulas", Toast.LENGTH_SHORT).show()
        }
        binding.buttonLogout.setOnClickListener {
            Toast.makeText(this, "Logout", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openTeacherList() {
        val intent = Intent(this, TeacherListActivity::class.java)
        startActivity(intent)
    }
}
