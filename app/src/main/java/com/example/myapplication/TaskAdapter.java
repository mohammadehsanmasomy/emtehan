package com.example.myapplication;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private List<Task> taskList;

    public TaskAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    public void updateList(List<Task> newList) {
        this.taskList = newList;
        notifyDataSetChanged(); // به روز رسانی لحظه‌ای UI
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());

        // فرمت زمان
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());
        holder.tvTime.setText(sdf.format(new Date(task.getTimestamp())));

        // ست کردن رنگ اولویت
        holder.tvPriority.setText(task.getPriority());
        GradientDrawable drawable = (GradientDrawable) holder.tvPriority.getBackground();

        switch (task.getPriority()) {
            case "High":
                drawable.setColor(holder.itemView.getContext().getResources().getColor(R.color.priority_high));
                break;
            case "Medium":
                drawable.setColor(holder.itemView.getContext().getResources().getColor(R.color.priority_medium));
                break;
            case "Low":
                drawable.setColor(holder.itemView.getContext().getResources().getColor(R.color.priority_low));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvPriority, tvTime;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            tvTime = itemView.findViewById(R.id.tvTime);
        }
    }
}