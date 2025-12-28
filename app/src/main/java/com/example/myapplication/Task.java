
package com.example.myapplication;

public class Task {
    private int id;
    private String title;
    private String priority; // "High", "Medium", "Low"
    private long timestamp; // زمان ایجاد به میلی ثانیه

    public Task(String title, String priority, long timestamp) {
        this.title = title;
        this.priority = priority;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getPriority() { return priority; }
    public long getTimestamp() { return timestamp; }

    // تبدیل اولویت به عدد برای مرتب‌سازی راحت‌تر (اختیاری اما هوشمندانه)
    public int getPriorityValue() {
        switch (priority) {
            case "High": return 1;
            case "Medium": return 2;
            case "Low": return 3;
            default: return 4;
        }
    }
}