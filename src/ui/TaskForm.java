package ui;

import controller.TaskManager;
import model.Task;

import javax.swing.*;
import java.awt.*;

public class TaskForm extends JFrame {

    public TaskForm(MainWindow mainWindow, TaskManager manager) {

        setTitle("Add Task");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2));

        JTextField txtId = new JTextField(String.valueOf(manager.generateTaskId()));
        txtId.setEditable(false);

        JTextField txtName = new JTextField();
        JTextArea txtDesc = new JTextArea();

        JComboBox<String> cmbStatus = new JComboBox<>(
                new String[]{"Not Started", "Ongoing", "Completed"});

        JButton btnSave = new JButton("Save Task");

        add(new JLabel("Task ID:"));
        add(txtId);
        add(new JLabel("Task Name:"));
        add(txtName);
        add(new JLabel("Description:"));
        add(txtDesc);
        add(new JLabel("Status:"));
        add(cmbStatus);
        add(btnSave);

        btnSave.addActionListener(e -> {
            if (txtName.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Task Name is required");
                return;
            }

            Task task = new Task(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtDesc.getText(),
                    cmbStatus.getSelectedItem().toString()
            );

            manager.addTask(task);
            mainWindow.refreshTable();
            dispose();
        });
    }
}
