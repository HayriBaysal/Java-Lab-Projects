package workshop;

import javax.swing.*;
import java.awt.*;

public class Main {

    static int totalFee = 0;

    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setSize(800, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel name = new JLabel("Participant name");
        name.setBounds(30, 10, 100, 20);
        panel.add(name);

        JTextPane namel = new JTextPane();
        namel.setBounds(30, 35, 180, 20);
        panel.add(namel);

        JLabel Workshop = new JLabel("Workshop");
        Workshop.setBounds(30, 80, 100, 20);
        panel.add(Workshop);

        String[] a = {"Design", "Robotics", "Coding"};
        JComboBox<String> combo = new JComboBox<String>(a);
        combo.setBounds(30, 110, 180, 20);
        combo.setSelectedItem(null);

        panel.add(combo);

        JLabel session = new JLabel("Session");
        session.setBounds(280, 10, 100, 20);
        panel.add(session);

        JRadioButton morning = new JRadioButton("Morning");
        morning.setBounds(280, 40, 90, 20);
        JRadioButton afternoon = new JRadioButton("Afternoon");
        afternoon.setBounds(370, 40, 90, 20);
        ButtonGroup group = new ButtonGroup();
        group.add(morning);
        group.add(afternoon);
        panel.add(morning);
        panel.add(afternoon);

        JLabel optional = new JLabel("Optional materials");
        optional.setBounds(280, 90, 120, 20);
        panel.add(optional);

        JCheckBox check = new JCheckBox("Materials kit (+30)");
        check.setBounds(280, 130, 150, 20);
        panel.add(check);

        JLabel total = new JLabel("Total fee : " + totalFee);
        total.setBounds(280, 160, 150, 20);
        panel.add(total);

        JButton confirm = new JButton("Confirm");
        confirm.setBounds(280, 320, 100, 40);
        panel.add(confirm);

        JButton clear = new JButton("Clear");
        clear.setBounds(400, 320, 100, 40);
        panel.add(clear);

        JLabel summary = new JLabel("Registration summary");
        summary.setBounds(560, 10, 1000, 40);
        panel.add(summary);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setBounds(560, 50, 200, 300);
        panel.add(area);

        JLabel robotics = new JLabel("Robotics: 150 TL");
        robotics.setBounds(30, 150, 120, 20);
        panel.add(robotics);
        JLabel design = new JLabel("Design: 100 TL");
        design.setBounds(30, 180, 120, 20);
        panel.add(design);
        JLabel coding = new JLabel("Coding: 120 TL");
        coding.setBounds(30, 210, 120, 20);
        panel.add(coding);

        combo.addActionListener(e -> {

            if (combo.getSelectedItem() == "Design") {
                totalFee = 150;
                if (check.isSelected()) {
                    totalFee += 30;
                }
                total.setText("Total fee : " + totalFee);

            }
            if (combo.getSelectedItem() == "Robotics") {
                totalFee = 100;
                if (check.isSelected()) {
                    totalFee += 30;
                }
                total.setText("Total fee : " + totalFee);
            }
            if (combo.getSelectedItem() == "Coding") {
                totalFee = 120;
                if (check.isSelected()) {
                    totalFee += 30;
                }
                total.setText("Total fee : " + totalFee);
            }

        });

        check.addActionListener(e -> {

            if (check.isSelected()) {
                totalFee += 30;
                total.setText("Total fee : " + totalFee);

            }
            else {
                totalFee -= 30;
                total.setText("Total fee : " + totalFee);
            }

        });

        JLabel error = new JLabel();
        error.setBounds(30, 300, 120, 20);
        panel.add(error);

        String deneme = "";

        confirm.addActionListener(e -> {

            error.setText("");
            error.setForeground(Color.RED);

            if (deneme.equalsIgnoreCase(namel.getText())) {
                error.setText("Enter participant name.");
                error.setBounds(30, 330, 150, 20);
                error.setVisible(true);

            }
            else if (combo.getSelectedItem() == null) {

                error.setText("Enter Workshop name.");
                error.setBounds(30, 330, 150, 20);
                error.setVisible(true);

            }

            else if (group.getSelection() == null) {

                error.setText("Enter Session name.");
                error.setBounds(30, 330, 150, 20);
                error.setVisible(true);

            }

            else {
                String b = " ";
                if (morning.isSelected()) {
                    b = "morning";
                }
                else if (afternoon.isSelected()) {
                    b = "afternoon";
                }
                String c = "No";
                if (check.isSelected()) {
                    c = "Yes";
                }

                area.setText("Name: " + namel.getText() + "\nWorkshop: " + combo.getSelectedItem() + "\nSession: " + b + "\nMaterials kit: " + c + "\nTotal fee: " + totalFee);
            }

        });

        clear.addActionListener(e -> {
            namel.setText("");
            combo.setSelectedItem(null);
            group.clearSelection();
            check.setSelected(false);
            totalFee = 0;
            total.setText("Total fee : " + totalFee);
            area.setText("");
            error.setText("");

        });

        frame.add(panel);
        frame.setVisible(true);

    }

}
