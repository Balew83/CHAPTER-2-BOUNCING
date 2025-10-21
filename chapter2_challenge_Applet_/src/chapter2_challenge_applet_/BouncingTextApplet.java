package chapter2_challenge_applet_;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

/**
 * Chapter 2 Challenge: The Applet Archaeologist
 * Project Name: Chapter2_Challenge_Applet
 * Author: Haftamu
 *
 * Description:
 * This nostalgic applet displays your name "Haftamu"
 * bouncing smoothly along a curved (sine wave) path
 * across the screen — like a wave motion.
 */

public class BouncingTextApplet extends Applet implements Runnable {

    private Thread thread;        // Animation thread
    private boolean running;      // Control flag
    private String text = "BALEW"; // Text to bounce
    private int x = 0;            // X position
    private int baseY = 100;      // Middle Y position
    private int amplitude = 40;   // Height of the wave
    private double angle = 0;     // Angle for sine wave
    private int speed = 5;        // Horizontal speed
    private int direction = 1;    // Movement direction (1 = right, -1 = left)

    @Override
    public void init() {
        // Set applet size and background color
        setSize(600, 300);
        setBackground(Color.BLACK);
    }

    @Override
    public void start() {
        // Start animation thread
        if (thread == null) {
            running = true;
            thread = new Thread(this);
            thread.start();
        }
    }

    @Override
    public void stop() {
        // Stop animation
        running = false;
        thread = null;
    }

    @Override
    public void run() {
        while (running) {
            // Move horizontally
            x += speed * direction;

            // Bounce back when hitting edges
            int textWidth = getFontMetrics(new Font("Arial", Font.BOLD, 28)).stringWidth(text);
            if (x < 0) {
                direction = 1;
            } else if (x + textWidth > getWidth()) {
                direction = -1;
            }

            // Update angle for smooth sine motion
            angle += 0.2;
            if (angle > 2 * Math.PI) angle = 0;

            // Redraw
            repaint();

            try {
                Thread.sleep(40);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        // Calculate curved (sine wave) Y position
        int y = baseY + (int) (Math.sin(angle) * amplitude);

        // Draw the text
        g.setColor(Color.CYAN);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.drawString(text, x, y);
    }
}
