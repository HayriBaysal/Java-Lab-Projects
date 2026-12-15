/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab1week12;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Main extends JPanel {

    private int minTens = 0;
    private int minOnes = 0;
    private int secTens = 0;
    private int secOnes = 0;
    private int recordCount = 0;
    private Timer timer;

    private JLabel timeLabel;
    private JTextArea recordedArea;
    private JButton startButton;
    private JButton stopButton;
    private JButton recordButton;
    private JButton restartButton;

    public Main() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 20, 20, 20));

        JPanel topPanel = new JPanel(new BorderLayout(0, 5));
        JLabel elapsedTitle = new JLabel("Elapsed time");
        

        timeLabel = new JLabel("00:00");
        timeLabel.setFont(new Font("Monospaced", Font.BOLD, 42));

        topPanel.add(elapsedTitle, BorderLayout.NORTH);
        topPanel.add(timeLabel, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        JPanel leftPanel = new JPanel(new BorderLayout(0, 8));
        JLabel controlsTitle = new JLabel("Controls");
        

        JPanel buttonsPanel = new JPanel(new GridLayout(4, 1, 0, 8));
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        recordButton = new JButton("Record");
        restartButton = new JButton("Restart");

        buttonsPanel.add(startButton);
        buttonsPanel.add(stopButton);
        buttonsPanel.add(recordButton);
        buttonsPanel.add(restartButton);

        leftPanel.add(controlsTitle, BorderLayout.NORTH);
        leftPanel.add(buttonsPanel, BorderLayout.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout(0, 8));
        JLabel recordedTitle = new JLabel("Recorded times");
        

        recordedArea = new JTextArea();
        recordedArea.setEditable(false);
        recordedArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        recordedArea.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
        JScrollPane scrollPane = new JScrollPane(recordedArea);

        rightPanel.add(recordedTitle, BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);

        setupTimerAndListeners();
    }

    private void setupTimerAndListeners() {
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                secOnes++;

                if (secOnes == 10) {
                    secOnes = 0;
                    secTens++;

                    if (secTens == 6) {
                        secTens = 0;
                        minOnes++;

                        if (minOnes == 10) {
                            minOnes = 0;
                            minTens++;

                            if (minTens == 10) {
                                minTens = 0;
                            }
                        }
                    }
                }

                timeLabel.setText(getFormattedTime());
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!timer.isRunning()) {
                    timer.start();
                }
            }
        });

        stopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (timer.isRunning()) {
                    timer.stop();
                }
            }
        });

        recordButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                recordCount++;
                recordedArea.append(recordCount + "   " + getFormattedTime() + "\n");
            }
        });

        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                minTens = 0;
                minOnes = 0;
                secTens = 0;
                secOnes = 0;
                recordCount = 0;
                timeLabel.setText("00:00");
                recordedArea.setText("");
            }
        });
    }

    private String getFormattedTime() {
        return "" + minTens + minOnes + ":" + secTens + secOnes;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Stopwatch with Recorded Times");
        frame.setSize(480, 340);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        Main panel = new Main();
        frame.add(panel);

        frame.setVisible(true);
    }
}
