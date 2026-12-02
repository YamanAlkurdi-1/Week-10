/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week.pkg10;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author LARTEK
 */
public class Week10 {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {

        JFrame frame = new JFrame("Workshop Registration");
        frame.setSize(750, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));

        // Title
        JLabel titleLabel = new JLabel(
            "Workshop Registration Form",
            JLabel.CENTER
        );

        panel.add(titleLabel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 2, 10, 10));

        // Participant Name
        formPanel.add(new JLabel("Participant Name:"));

        JTextField nameField = new JTextField();
        formPanel.add(nameField);

        // Workshop
        formPanel.add(new JLabel("Workshop:"));

        String[] workshops = {
            "Robotics - 150 TL",
            "Design - 100 TL",
            "Coding - 120 TL"
        };

        JComboBox<String> workshopBox =
            new JComboBox<>(workshops);

        workshopBox.setSelectedIndex(-1);
        formPanel.add(workshopBox);

        // Session
        formPanel.add(new JLabel("Session:"));

        JRadioButton morningRadio =
            new JRadioButton("Morning");

        JRadioButton afternoonRadio =  
            new JRadioButton("Afternoon");

        ButtonGroup sessionGroup = new ButtonGroup();

        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);

        JPanel sessionPanel = new JPanel();

        sessionPanel.add(morningRadio);
        sessionPanel.add(afternoonRadio);

        formPanel.add(sessionPanel);

        // Materials
        formPanel.add(new JLabel("Optional Materials:"));

        JCheckBox materialsCheck =
            new JCheckBox("Materials Kit (+30 TL)");

        formPanel.add(materialsCheck);

        // Total Fee
        formPanel.add(new JLabel("Total Fee:"));

        JLabel totalLabel = new JLabel("0 TL");
        formPanel.add(totalLabel);

        // Buttons
        JButton confirmButton = new JButton("Confirm");
        JButton clearButton = new JButton("Clear");

        formPanel.add(confirmButton);
        formPanel.add(clearButton);

        // Add Form to West
        panel.add(formPanel, BorderLayout.CENTER);

        // Summary Area
        JTextArea summaryArea = new JTextArea(10, 20);
        summaryArea.setEditable(false);

        JScrollPane scrollPane =
            new JScrollPane(summaryArea);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Registration Summary")
        );

        panel.add(scrollPane, BorderLayout.EAST);

        // Status Label
        JLabel status = new JLabel(" ");
        status.setForeground(Color.RED);

        panel.add(status, BorderLayout.SOUTH);

        // Confirm Button
        confirmButton.addActionListener(e -> {

            String name = nameField.getText().trim();

            if (name.isEmpty()) {
                status.setText("Please enter your name!");
                return;
            }

            if (workshopBox.getSelectedIndex() == -1) {
                status.setText("Please select a workshop!");
                return;
            }

            if (!morningRadio.isSelected() &&
                !afternoonRadio.isSelected()) {

                status.setText("Please select a session!");
                return;
            }

            int fee = 0;

            if (workshopBox.getSelectedIndex() == 0) {
                fee = 150;
            }
            else if (workshopBox.getSelectedIndex() == 1) {
                fee = 100;
            }
            else if (workshopBox.getSelectedIndex() == 2) {
                fee = 120;
            }

            if (materialsCheck.isSelected()) {
                fee += 30;
            }

            totalLabel.setText(fee + " TL");

            String session = "";

            if (morningRadio.isSelected()) {
                session = "Morning";
            }
            else {
                session = "Afternoon";
            }

            String materials = "";

            if (materialsCheck.isSelected()) {
                materials = "Yes";
            }     
            else {
                materials = "No";
            }

            String workshop =
                workshopBox.getSelectedItem().toString();

            summaryArea.setText(
                "Name: " + name + "\n" +
                "Workshop: " + workshop + "\n" +
                "Session: " + session + "\n" +
                "Materials Kit: " + materials + "\n" +
                "Total Fee: " + fee + " TL"
            );

            status.setForeground(Color.GREEN);
            status.setText("Registration successful!");

        });

        // Clear Button
        clearButton.addActionListener(e -> {

            nameField.setText("");

            workshopBox.setSelectedIndex(-1);

            sessionGroup.clearSelection();

            materialsCheck.setSelected(false);

            totalLabel.setText("0 TL");

            summaryArea.setText("");

            status.setForeground(Color.RED);
            status.setText(" ");

        });

        frame.add(panel);

        frame.setVisible(true);
    }
}

    

