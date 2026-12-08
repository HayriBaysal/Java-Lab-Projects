package proglabweek11;

import javax.swing.*;
import java.awt.*;

class Panel extends JPanel {

    private int time = 0;               // aktif fazda geçen toplam saniye (0-19)
    private final Timer timer;

    // Ana renkler; yanık hâli darker(), aktif hâli brighter() ile elde edilir
    private final Color red    = new Color(180, 0, 0);
    private final Color yellow = new Color(180, 150, 0);
    private final Color green  = new Color(0, 160, 0);

    public Panel() {
        setLayout(null);
        setSize(200, 400);

        timer = new Timer(1000, (e) -> {
            time += 1;
            if (time >= 20) {           // 10 + 3 + 7 = 20 sn, döngü başa döner
                time = 0;
            }
            repaint();
        });
        timer.start();
    }

    // Restart: kırmızıya dön, sayacı sıfırla, timer'ı yeniden başlat
    public void restart() {
        time = 0;
        timer.restart();                // bir sonraki tick tam 1 sn sonra gelir
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Gövde
        g.setColor(Color.BLACK);
        g.fillRect(70, 80, 60, 170);

        // Söner (sönük) lambalar: darker()
        g.setColor(red.darker().darker());
        g.fillOval(85, 100, 30, 30);
        g.setColor(yellow.darker().darker());
        g.fillOval(85, 150, 30, 30);
        g.setColor(green.darker().darker());
        g.fillOval(85, 200, 30, 30);

        // Aktif lamba: brighter()
        if (time < 10) {                                  // Kırmızı 10 sn
            g.setColor(red.brighter());
            g.fillOval(85, 100, 30, 30);
            g.setColor(Color.BLACK);
            g.drawString("Red: " + (10 - time) + "s", 75, 280);
        } else if (time < 13) {                           // Sarı 3 sn
            g.setColor(yellow.brighter());
            g.fillOval(85, 150, 30, 30);
            g.setColor(Color.BLACK);
            g.drawString("Yellow: " + (13 - time) + "s", 70, 280);
        } else {                                          // Yeşil 7 sn
            g.setColor(green.brighter());
            g.fillOval(85, 200, 30, 30);
            g.setColor(Color.BLACK);
            g.drawString("Green: " + (20 - time) + "s", 70, 280);
        }
    }
}

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(240, 440);
        frame.setLocationRelativeTo(null);
        Panel panel = new Panel();

        JButton reset = new JButton("Restart");
        reset.addActionListener(e -> panel.restart());
        reset.setBounds(60, 300, 100, 50);

        panel.add(reset);
        frame.add(panel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}