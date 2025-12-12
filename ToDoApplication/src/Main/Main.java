package Main;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("To-Do Application");
        AppPanel appPanel = new AppPanel();

        frame.pack();  // Automatically sizes to preferred size
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(600,800);

        frame.add(appPanel);
        frame.setVisible(true);
    }
}