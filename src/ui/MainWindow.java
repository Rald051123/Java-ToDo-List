package ui;

import controller.TaskManager;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {

    private TaskManager taskManager;
    private DefaultTableModel tableModel;
    private TaskForm taskForm;

    public MainWindow(TaskManager taskManager) {
        this.taskManager = taskManager;

        setTitle("To-Do List");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton btnAdd = new JButton("Add Task");
        add(btnAdd, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(
                new String[]{"Task ID", "Task Name", "Description", "Status"}, 0);

        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> {
            if (taskForm == null || !taskForm.isVisible()) {
                taskForm = new TaskForm(this, taskManager);
                taskForm.setVisible(true);
            }
        });
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Task t : taskManager.getTasks()) {
            tableModel.addRow(new Object[]{
                    t.getTaskId(),
                    t.getTaskName(),
                    t.getTaskDescription(),
                    t.getStatus()
            });
        }
    }
}
