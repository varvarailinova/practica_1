package com.example.simplenotes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView


class NotesAdapter(

    private val onDeleteClick: (Note) -> Unit
) : ListAdapter<Note, NotesAdapter.NoteViewHolder>(NoteDiffCallback) {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)

        val itemView = layoutInflater.inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(itemView)
    }


    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {

        val currentNote = getItem(position)
        holder.bind(currentNote)
    }


    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        private val btnDelete: Button = itemView.findViewById(R.id.btnDelete)

        fun bind(note: Note) {

            tvTitle.text = note.title
            tvContent.text = note.content


            btnDelete.setOnClickListener {
                onDeleteClick(note)
            }
        }
    }

    // Companion object для DiffUtil
    companion object {

        private val NoteDiffCallback = object : DiffUtil.ItemCallback<Note>() {

            override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
                return oldItem == newItem
            }
        }
    }
}