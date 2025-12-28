package com.example.myapplication;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private DatabaseHelper db;
    private List<Task> originalTaskList; // لیست اصلی از دیتابیس

    // متغیر برای نگهداری وضعیت فعلی مرتب‌سازی
    private TaskManager.SortType currentSortType = TaskManager.SortType.BY_TIME;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // initialize
        db = new DatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerView);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // لود داده‌ها
        loadData();
    }

    private void loadData() {
        // دریافت داده خام از دیتابیس
        originalTaskList = db.getAllTasks();

        // اعمال مرتب‌سازی فعلی
        applySorting();
    }

    // اعمال منطق مرتب‌سازی و بروزرسانی آداپتور
    private void applySorting() {
        List<Task> sortedList = TaskManager.sortTasks(originalTaskList, currentSortType);

        if (adapter == null) {
            adapter = new TaskAdapter(sortedList);
            recyclerView.setAdapter(adapter);
        } else {
            adapter.updateList(sortedList);
        }
    }

    // منوی مرتب‌سازی در Toolbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu); // منو را اینجا می‌سازیم
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_sort_priority) {
            currentSortType = TaskManager.SortType.BY_PRIORITY;
            applySorting();
            return true;
        } else if (id == R.id.action_sort_time) {
            currentSortType = TaskManager.SortType.BY_TIME;
            applySorting();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // دکمه افزودن
    @Override
    protected void onResume() {
        super.onResume();
        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showAddTaskDialog());
    }

    private void showAddTaskDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Task");

        View view = getLayoutInflater().inflate(R.layout.dialog_add_task, null); // نیاز به ساخت این لی‌اوت داریم (در ادامه می‌گذارم)
        final EditText inputTitle = view.findViewById(R.id.etTitle);

        // ساده‌ترین راه برای انتخاب اولویت بدون Spinner جداگانه در اینجا استفاده از گزینه‌هاست
        // اما برای زیبایی از یک آرایه ساده استفاده می‌کنیم

        builder.setView(view);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String title = inputTitle.getText().toString();
            // برای سادگی، اولویت را رندوم یا پیش‌فرض می‌گذاریم، یا می‌توانید یک Spinner دیگر اضافه کنید
            // اینجا Medium را پیش‌فرض می‌گذاریم
            String priority = "Medium";

            if (!title.isEmpty()) {
                Task newTask = new Task(title, priority, System.currentTimeMillis());
                db.addTask(newTask);
                loadData(); // رفرش لیست
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
}
