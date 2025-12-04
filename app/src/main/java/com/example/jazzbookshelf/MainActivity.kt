package com.example.jazzbookshelf

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.jazzbookshelf.adapter.BooksAdapter
import com.example.jazzbookshelf.model.BookItem
import com.example.jazzbookshelf.network.RetrofitClient
import com.example.jazzbookshelf.ui.BookDetailActivity
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var booksAdapter: BooksAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        progressBar = findViewById(R.id.progressBar)

        setupRecyclerView()
        loadBooks()
    }

    private fun setupRecyclerView() {
        booksAdapter = BooksAdapter(emptyList()) { book ->
            onBookClicked(book)
        }

        recyclerView.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = booksAdapter
        }
    }

    private fun loadBooks() {
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = RetrofitClient.apiService.searchBooks("jazz history")

                progressBar.visibility = View.GONE

                response.items?.let { books ->
                    booksAdapter.updateBooks(books)
                } ?: run {
                    Toast.makeText(
                        this@MainActivity,
                        "No se encontraron libros",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this@MainActivity,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun onBookClicked(book: BookItem) {
        // Abrir actividad de detalles
        val intent = Intent(this, BookDetailActivity::class.java).apply {
            putExtra("BOOK_ID", book.id)
            putExtra("BOOK_TITLE", book.volumeInfo.title)
            putExtra("BOOK_AUTHOR", book.volumeInfo.authors?.joinToString(", "))
            putExtra("BOOK_IMAGE", book.volumeInfo.imageLinks?.thumbnail)
        }
        startActivity(intent)
    }
}