
package com.example.myapplication;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TaskManager {

    public enum SortType {
        BY_PRIORITY,
        BY_TIME
    }

    // این متد لیست خام را گرفته و بر اساس انتخاب کاربر مرتب می‌کند
    public static List<Task> sortTasks(List<Task> tasks, SortType sortType) {
        if (tasks == null || tasks.isEmpty()) return tasks;

        switch (sortType) {
            case BY_PRIORITY:
                // مرتب‌سازی بر اساس اولویت (High -> Low)
                Collections.sort(tasks, new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        return Integer.compare(t1.getPriorityValue(), t2.getPriorityValue());
                    }
                });
                break;

            case BY_TIME:
                // مرتب‌سازی بر اساس زمان (جدیدترین -> قدیمی‌ترین)
                Collections.sort(tasks, new Comparator<Task>() {
                    @Override
                    public int compare(Task t1, Task t2) {
                        return Long.compare(t2.getTimestamp(), t1.getTimestamp()); // نزولی
                    }
                });
                break;
        }
        return tasks;
    }
}