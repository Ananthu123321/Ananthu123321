package com.getwellsoon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.sound.sampled.*;
import java.io.File;

public class GetWellSoon extends JPanel implements ActionListener {

    private final ArrayList<Heart> hearts = new ArrayList<>();
    private final javax.swing.Timer timer;
    private final Random random = new Random();
    private final String message = "🌼 Get Well Soon, My Dear Friend! 🌼";
    private final JButton smileButton;
    private final JLabel smileLabel;
    private Clip clip; // for music
    private Image backgroundImage; // 🌳 background image

    private final String[] smileMessages = {
        "💖 You’re stronger than you think!",
        "🌈 Brighter days are coming!",
        "🐱 A cute kitten says: ‘Stay pawsitive!’",
        "🌸 Take it easy. You deserve rest!",
        "😄 You make the world brighter!",
        "☕ Sending cozy vibes your way!"
    };

    public GetWellSoon() {
        setLayout(null);

        // 🌸 Load background image
        backgroundImage = new ImageIcon("src/main/resources/rows-beautiful-pink-flowers-trees.jpg").getImage();

        setBackground(new Color(255, 240, 245)); // soft backup color

        // Floating hearts animation
        timer = new javax.swing.Timer(40, this);
        timer.start();
        for (int i = 0; i < 15; i++) {
            hearts.add(new Heart(random.nextInt(800), random.nextInt(600)));
        }

        // “Click for a Smile” button
        smileButton = new JButton("Click for a Smile 😊");
        smileButton.setFont(new Font("SansSerif", Font.BOLD, 18));
        smileButton.setBackground(new Color(255, 182, 193, 180));
        smileButton.setBounds(280, 400, 240, 40);
        smileButton.addActionListener(e -> showSmileMessage());
        add(smileButton);

        // Label for smile message
        smileLabel = new JLabel("", SwingConstants.CENTER);
        smileLabel.setFont(new Font("Serif", Font.PLAIN, 22));
        smileLabel.setBounds(100, 450, 600, 50);
        smileLabel.setForeground(new Color(80, 0, 80));
        add(smileLabel);

        // Try to load soft music
        playBackgroundMusic("src/main/resources/Beauty.wav");
    }

    private void playBackgroundMusic(String filepath) {
        try {
            File file = new File(filepath);
            if (file.exists()) {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
                clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                System.out.println("Music file not found: " + filepath);
            }
        } catch (Exception e) {
            System.out.println("Could not play music: " + e.getMessage());
        }
    }

    public void cleanup() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
        timer.stop();
    }

  private void showSmileMessage() {
    String randomMessage = smileMessages[random.nextInt(smileMessages.length)];
    // Add fade-in effect
    new Thread(() -> {
        try {
            for (int i = 0; i <= 10; i++) {
                smileLabel.setForeground(new Color(80, 0, 80, i * 25));
                Thread.sleep(40);
            }
            smileLabel.setText(randomMessage);
            for (int i = 0; i <= 10; i++) {
                smileLabel.setForeground(new Color(80, 0, 80, i * 25));
                Thread.sleep(40);
            }
        } catch (InterruptedException ignored) {}
    }).start();
}

    @Override
    protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    Graphics2D g2 = (Graphics2D) g;
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    // 🌸 Draw background image scaled to window size
    if (backgroundImage != null) {
        g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }

    // 🌼 Semi-transparent panel for title and text
    g2.setColor(new Color(255, 255, 255, 180)); // soft white overlay
    g2.fillRoundRect(80, 60, getWidth() - 160, 100, 30, 30); // behind title
    g2.fillRoundRect(100, 420, getWidth() - 200, 100, 30, 30); // behind message

    // 🌈 Draw title message with shadow
    g2.setFont(new Font("Serif", Font.BOLD, 36));
    FontMetrics fm = g2.getFontMetrics();
    int x = (getWidth() - fm.stringWidth(message)) / 2;
    g2.setColor(new Color(100, 0, 100, 160)); // shadow
    g2.drawString(message, x + 2, 132);
    g2.setColor(new Color(60, 0, 90)); // main title color
    g2.drawString(message, x, 130);

    // 💖 Draw floating hearts
    for (Heart h : hearts) {
        h.draw(g2);
    }
}
    @Override
    public void actionPerformed(ActionEvent e) {
        for (Heart h : hearts) {
            h.move();
            if (h.y < -20) {
                h.y = 600 + random.nextInt(100);
                h.x = random.nextInt(800);
            }
        }
        repaint();
    }

    // Inner class for floating hearts
    private static class Heart {
        int x, y;
        Color color;
        Random r = new Random();

        public Heart(int x, int y) {
            this.x = x;
            this.y = y;
            this.color = new Color(255, r.nextInt(100) + 100, r.nextInt(150) + 100);
        }

        public void move() {
            y -= 2;
        }

        public void draw(Graphics2D g) {
            g.setColor(color);
            g.fillOval(x, y, 10, 10);
            g.fillOval(x + 10, y, 10, 10);
            int[] xPoints = {x, x + 20, x + 10};
            int[] yPoints = {y + 10, y + 10, y + 20};
            g.fillPolygon(xPoints, yPoints, 3);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Get Well Soon 💖");
        GetWellSoon panel = new GetWellSoon();
        frame.add(panel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                panel.cleanup();
            }
        });
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}