package com.example.jazzbookshelf.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.jazzbookshelf.R
import com.example.jazzbookshelf.model.BookItem

class BooksAdapter(
    private var books: List<BookItem>,
    private val onBookClick: (BookItem) -> Unit
) : RecyclerView.Adapter<BooksAdapter.BookViewHolder>() {

    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivBookCover: ImageView = view.findViewById(R.id.ivBookCover)
        val tvBookTitle: TextView = view.findViewById(R.id.tvBookTitle)
        val tvBookAuthor: TextView = view.findViewById(R.id.tvBookAuthor)
        val tvBookPublisher: TextView = view.findViewById(R.id.tvBookPublisher)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]

        holder.tvBookTitle.text = book.volumeInfo.title ?: "Sin título"
        holder.tvBookAuthor.text = book.volumeInfo.authors?.joinToString(", ") ?: "Autor desconocido"
        holder.tvBookPublisher.text = book.volumeInfo.publisher ?: "Editorial desconocida"

        // Cargar imagen con Glide
        val imageUrl = book.volumeInfo.imageLinks?.thumbnail?.replace("http://", "https://")
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            .into(holder.ivBookCover)

        holder.itemView.setOnClickListener {
            onBookClick(book)
        }
    }

    override fun getItemCount() = books.size

    fun updateBooks(newBooks: List<BookItem>) {
        books = newBooks
        notifyDataSetChanged()
    }
}