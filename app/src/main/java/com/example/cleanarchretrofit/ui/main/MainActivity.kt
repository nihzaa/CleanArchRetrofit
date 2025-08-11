package com.example.cleanarchretrofit.ui.main

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import androidx.lifecycle.lifecycleScope
import com.example.cleanarchretrofit.R
import com.example.cleanarchretrofit.ui.adapter.UserAdapter
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: UserViewModel by viewModels()
    private lateinit var adapter: UserAdapter
    private lateinit var progress: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        adapter = UserAdapter(mutableListOf())

        val recyclerView = findViewById<RecyclerView>(R.id.rv_users)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        progress = findViewById(R.id.progressBar) // tambahkan progressBar di layoutmu

        observeUi()
        viewModel.loadUsers("2")
    }

    private fun observeUi() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is UserUiState.Loading -> {
                        progress.visibility = View.VISIBLE
                    }
                    is UserUiState.Success -> {
                        progress.visibility = View.GONE
                        adapter.setUsers(state.users)
                    }
                    is UserUiState.Empty -> {
                        progress.visibility = View.GONE
                        adapter.setUsers(emptyList())
                        Toast.makeText(this@MainActivity, "No users", Toast.LENGTH_SHORT).show()
                    }
                    is UserUiState.Error -> {
                        progress.visibility = View.GONE
                        Toast.makeText(this@MainActivity, state.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}