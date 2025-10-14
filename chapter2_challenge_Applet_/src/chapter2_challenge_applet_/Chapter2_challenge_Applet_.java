/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package chapter2_challenge_applet_;
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
public class Chapter2_challenge_Applet_ {

public class BouncingTextApplet extends Applet implements Runnable {
    
    private String text;        // Text to display
    private int x;              // X-coordinate of text
    private int y;              // Y-coordinate of text
    private Thread thread;      // Thread for animation
    private int speed = 5;      // Speed of movement

    @Override
    public void init() {
        // Set applet size and background color
        setSize(400, 200);
        setBackground(Color.black);

        // Initialize text and starting position
        text = "Haftamu";  // Replace with your name
        x = 0;
        y = 100;  // Vertical position
    }

    @Override
    public void start() {
        // Create and start animation thread
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void stop() {
        // Stop the thread
        thread = null;
    }

    @Override
    public void run() {
        while (Thread.currentThread() == thread) {
            // Move text to the right
            x += speed;

            // Reset if text reaches right edge
            if (x > getWidth()) {
                x = -getFontMetrics(getFont()).stringWidth(text);
            }

            // Request repaint
            repaint();

            try {
                // Pause for smooth animation
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        // Set text color and draw
        g.setColor(Color.yellow);
        g.drawString(text, x, y);
    }
}

    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
