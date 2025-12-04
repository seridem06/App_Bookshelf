package com.example.jazzbookshelf.ui

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.jazzbookshelf.R
import com.example.jazzbookshelf.network.RetrofitClient
import kotlinx.coroutines.launch

class BookDetailActivity : AppCompatActivity() {

    private lateinit var ivBookCover: ImageView
    private lateinit var ivBackButton: ImageView
    private lateinit var tvTitle: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var tvPublisher: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvPages: TextView
    private lateinit var tvDescription: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        // Inicializar vistas
        ivBookCover = findViewById(R.id.ivBookCoverDetail)
        ivBackButton = findViewById(R.id.ivBackButton)
        tvTitle = findViewById(R.id.tvDetailTitle)
        tvAuthor = findViewById(R.id.tvDetailAuthor)
        tvPublisher = findViewById(R.id.tvDetailPublisher)
        tvDate = findViewById(R.id.tvDetailDate)
        tvPages = findViewById(R.id.tvDetailPages)
        tvDescription = findViewById(R.id.tvDetailDescription)
        progressBar = findViewById(R.id.progressBarDetail)

        // Configurar botón de volver
        ivBackButton.setOnClickListener {
            finish()
        }

        // Obtener datos del intent
        val bookId = intent.getStringExtra("BOOK_ID")
        val bookTitle = intent.getStringExtra("BOOK_TITLE")
        val bookAuthor = intent.getStringExtra("BOOK_AUTHOR")
        val bookImage = intent.getStringExtra("BOOK_IMAGE")

        // Mostrar datos básicos inmediatamente
        tvTitle.text = bookTitle ?: "Sin título"
        tvAuthor.text = bookAuthor ?: "Autor desconocido"

        // Cargar imagen
        Glide.with(this)
            .load(bookImage?.replace("http://", "https://"))
            .placeholder(R.drawable.ic_launcher_background)
            .into(ivBookCover)

        // Cargar detalles completos del libro
        if (bookId != null) {
            loadBookDetails(bookId)
        }
    }

    private fun loadBookDetails(bookId: String) {
        progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val bookDetail = RetrofitClient.apiService.getBookDetail(bookId)
                val volumeInfo = bookDetail.volumeInfo

                progressBar.visibility = View.GONE

                // Actualizar información
                tvPublisher.text = volumeInfo.publisher ?: "No disponible"
                tvDate.text = volumeInfo.publishedDate ?: "No disponible"
                tvPages.text = volumeInfo.pageCount?.toString() ?: "No disponible"
                tvDescription.text = volumeInfo.description ?: "No hay descripción disponible"

            } catch (e: Exception) {
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this@BookDetailActivity,
                    "Error al cargar detalles: ${e.message}",
                    Toast.LENGTH_SHORT
                ).show()

                // Mostrar valores por defecto
                tvPublisher.text = "No disponible"
                tvDate.text = "No disponible"
                tvPages.text = "No disponible"
                tvDescription.text = "No se pudo cargar la descripción"
            }
        }
    }
}