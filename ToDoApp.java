import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToDoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton;
    JButton deleteButton;

    DefaultListModel<String> taskModel;
    JList<String> taskList;

    public ToDoApp() {

        setTitle("To-Do List App");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        taskField = new JTextField(20);

        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        taskModel = new DefaultListModel<>();

        taskList = new JList<>(taskModel);

        JScrollPane scrollPane =
                new JScrollPane(taskList);

        JPanel topPanel = new JPanel();

        topPanel.add(taskField);
        topPanel.add(addButton);

        JPanel bottomPanel = new JPanel();

        bottomPanel.add(deleteButton);

        setLayout(new BorderLayout());

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            String task = taskField.getText().trim();

            if (!task.isEmpty()) {

                taskModel.addElement(task);

                taskField.setText("");
            }
        }

        if (e.getSource() == deleteButton) {

            int selectedIndex =
                    taskList.getSelectedIndex();

            if (selectedIndex != -1) {

                taskModel.remove(selectedIndex);
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new ToDoApp());
    }
}