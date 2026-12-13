package com.example.minipos

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val viewModel: MenuViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recycler = findViewById<RecyclerView>(R.id.recycler)
        val progress = findViewById<ProgressBar>(R.id.progress)
        val errorBox = findViewById<View>(R.id.errorBox)
        val errorText = findViewById<TextView>(R.id.errorText)
        val retry = findViewById<Button>(R.id.retryButton)

        val adapter = CategoryAdapter()
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
        retry.setOnClickListener { viewModel.load() }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    progress.visibility = if (state is UiState.Loading) View.VISIBLE else View.GONE
                    errorBox.visibility = if (state is UiState.Error) View.VISIBLE else View.GONE
                    recycler.visibility = if (state is UiState.Success) View.VISIBLE else View.GONE
                    when (state) {
                        is UiState.Success -> adapter.submitList(state.categories)
                        is UiState.Error -> errorText.text = state.message
                        is UiState.Loading -> {}
                    }
                }
            }
        }
    }
}