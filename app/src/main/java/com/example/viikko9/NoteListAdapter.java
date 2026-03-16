package com.example.viikko9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NoteListAdapter extends RecyclerView.Adapter<NoteViewHolder> {
    private ArrayList<Note> notes;

    public NoteListAdapter(Context context, ArrayList<Note> notes) {
        this.notes = notes;
    }
    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.note_view, parent, false);
        return new NoteViewHolder(view);
    }


    @Override
    public void onBindViewHolder(NoteViewHolder holder, int position) {
        Note note = notes.get(position);
        holder.NoteIdText.setText(String.valueOf(note.Id));
        holder.NoteTimeAndDateText.setText(note.timeAndDate);
        holder.NoteTitleText.setText(note.title);
        holder.NoteContentText.setText(note.content);
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}
