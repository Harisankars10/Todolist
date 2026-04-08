package com.example.todolist;
import com.example.todolist.Model.ToDoModel;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.example.todolist.Model.ToDoModel;
import com.example.todolist.Utils.RecyclerItemTouchHelper;
import com.example.todolist.Utils.DatabaseHandler;
import com.example.todolist.Utils.RecyclerItemTouchHelper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.todolist.DialogCloseListener;
import com.example.todolist.Utils.RecyclerItemTouchHelper;
import com.example.todolist.Adapter.ToDoAdapter;
import com.example.todolist.Model.ToDoModel;
import com.example.todolist.Utils.DatabaseHandler;
import com.example.todolist.DialogCloseListener;
import com.example.todolist.Utils.RecyclerItemTouchHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.todolist.DialogCloseListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity implements DialogCloseListener {

    private RecyclerView taskRecyclerView;
    private ToDoAdapter tasksAdapter;
    private FloatingActionButton fab;
    private List<ToDoModel> taskList;
    private DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Safe ActionBar hide
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Database
        db = new DatabaseHandler(this);
        db.openDatabase();

        // RecyclerView setup
        taskList = new ArrayList<>();
        taskRecyclerView = findViewById(R.id.tasksRecyclerView);
        taskRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        tasksAdapter = new ToDoAdapter(db, this);
        taskRecyclerView.setAdapter(tasksAdapter);

        // Swipe actions (delete/edit)
        ItemTouchHelper itemTouchHelper =
                new ItemTouchHelper(new RecyclerItemTouchHelper(tasksAdapter, this));
        itemTouchHelper.attachToRecyclerView(taskRecyclerView);

        // Load data
        taskList = db.getAllTasks();
        Collections.reverse(taskList);
        tasksAdapter.setTasks(taskList);

        // FAB click → open dialog
        fab = findViewById(R.id.fab);
        fab.setOnClickListener(v ->
                AddNewTask.newInstance().show(getSupportFragmentManager(), AddNewTask.TAG)
        );
    }

    // Refresh when dialog closes
    @Override
    public void handleDialogClose(DialogInterface dialog) {
        taskList = db.getAllTasks();
        Collections.reverse(taskList);
        tasksAdapter.setTasks(taskList);
        tasksAdapter.notifyDataSetChanged();
    }
}