package Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.font.TextAttribute;
import java.util.Map;
import java.util.Objects;

public class AppPanel extends JPanel {

    int screenWidth = 600, screenHeight = 800;

    JPanel tasksContainer, textPanel;
    JTextArea textArea;

    public AppPanel() {
        setSize(new Dimension(screenWidth, screenHeight));
        setBackground(Color.BLACK);
        setFocusable(true);
        setLayout(new BorderLayout());

        textArea = new JTextArea();
        textArea.setForeground(Color.WHITE);
        textArea.setBackground(Color.BLACK);
        textArea.setFont(new Font("San Francisco", Font.BOLD, 30));
        textArea.setText("                        The To Do List");

        tasksContainer = new JPanel();
        tasksContainer.setLayout(new BoxLayout(tasksContainer, BoxLayout.Y_AXIS));
        tasksContainer.setBackground(Color.BLACK);
        tasksContainer.setVisible(true);

        JScrollPane scrollPane = new JScrollPane(tasksContainer);
        scrollPane.setPreferredSize(new Dimension(600, 600));
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        JButton addTask = new JButton("Add new Task !!!");
        addTask.setFont(new Font("San Francisco", Font.BOLD, 30));
        addTask.setPreferredSize(new Dimension(600, 75));
        addTask.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTask();
            }
        });


        add(textArea, BorderLayout.PAGE_START);
        add(scrollPane, BorderLayout.CENTER);
        add(addTask, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void addTask(){

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setMaximumSize(new Dimension(550, 50));
        panel.setBackground(Color.LIGHT_GRAY); // Optional for visibility

        JCheckBox checkBox = new JCheckBox();
        JTextField textField = new JTextField();
        JButton deleteButton = new JButton("X");

        textField.setFont(new Font("San Francisco", Font.BOLD, 30));


        deleteButton.setFocusable(false);
        deleteButton.addActionListener(e -> {
            tasksContainer.remove(panel);
            tasksContainer.revalidate();
            tasksContainer.repaint();
        });

        checkBox.addActionListener(e -> {

            Map<TextAttribute, Object> attributes = (Map<TextAttribute, Object>) textField.getFont().getAttributes();
            if(checkBox.isSelected()){

                attributes.put(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON);
                textField.setFont(textField.getFont().deriveFont(attributes).deriveFont(Font.BOLD, 30f));
                textField.setText(textField.getText());
            }else{
                attributes.put(TextAttribute.STRIKETHROUGH, false);
                textField.setFont(textField.getFont().deriveFont(attributes).deriveFont(Font.BOLD, 30));
                textField.setText(textField.getText());
            }
        });

        panel.add(checkBox, BorderLayout.WEST);
        panel.add(textField, BorderLayout.CENTER);
        panel.add(deleteButton, BorderLayout.EAST);

        tasksContainer.add(panel);
        tasksContainer.revalidate();
        tasksContainer.repaint();
    }
}