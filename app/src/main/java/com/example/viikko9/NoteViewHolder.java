package com.example.viikko9;

import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class NoteViewHolder extends RecyclerView.ViewHolder {
    TextView NoteIdText, NoteTimeAndDateText, NoteTitleText, NoteContentText;

    public NoteViewHolder(android.view.View itemView) {
        super(itemView);
        NoteIdText = itemView.findViewById(R.id.NoteIdText);
        NoteTimeAndDateText = itemView.findViewById(R.id.NoteTimeAndDateText);
        NoteTitleText = itemView.findViewById(R.id.NoteTitleText);
        NoteContentText = itemView.findViewById(R.id.NoteContentText);
    }
}
