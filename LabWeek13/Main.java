package lab1week13;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Move a Ball");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.add(new BallPanel());
        frame.setVisible(true);
    }
}

class BallPanel extends JPanel {

    private int ballX;
    private int ballY;
    private int targetX;
    private int targetY;
    private final int ballRadius = 15;
    private final int targetRadius = 5;
    private final int step = 4;
    private boolean initialized = false;
    private boolean hasTarget = false;
    private final Timer timer;

    public BallPanel() {
        setBackground(Color.WHITE);

        timer = new Timer(16, e -> {
            if (!initialized || !hasTarget) {
                return;
            }

            if (Math.abs(targetX - ballX) <= step) {
                ballX = targetX;
            } else if (ballX < targetX) {
                ballX += step;
            } else {
                ballX -= step;
            }

            if (Math.abs(targetY - ballY) <= step) {
                ballY = targetY;
            } else if (ballY < targetY) {
                ballY += step;
            } else {
                ballY -= step;
            }

            if (ballX == targetX && ballY == targetY) {
                hasTarget = false;
                ((Timer) e.getSource()).stop();
            }

            repaint();
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                targetX = e.getX();
                targetY = e.getY();
                hasTarget = true;
                if (!timer.isRunning()) {
                    timer.start();
                }
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!initialized) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
            targetX = ballX;
            targetY = ballY;
            initialized = true;
        }

        if (hasTarget) {
            g.setColor(Color.RED);
            g.fillOval(targetX - targetRadius, targetY - targetRadius, targetRadius * 2, targetRadius * 2);
        }

        g.setColor(Color.BLUE);
        g.fillOval(ballX - ballRadius, ballY - ballRadius, ballRadius * 2, ballRadius * 2);
    }
}
