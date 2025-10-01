package com.raketlabs.clicker;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Timer;
import java.util.TimerTask;

public class Clicker extends JFrame {

    public Clicker() {
        setTitle("Mouse Tracker");
        setSize(320, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        // Track mouse movement across the screen
        Timer timer1 = new Timer();
        long delay1 = 10;
        TimerTask trackTask = new TimerTask() {
            @Override
            public void run() {
                Point mousePos = MouseInfo.getPointerInfo().getLocation();
                Clicker.this.setTitle("Mouse at: (" + mousePos.x + ", " + mousePos.y + ")");
            };
        };
        timer1.scheduleAtFixedRate(trackTask, delay1, delay1);

        // Simulate mouse click every 5 seconds
        Timer timer2 = new Timer();
        long delay2 = 5000;
        TimerTask clickTask = new TimerTask() {
            @Override
            public void run() {
                try {
                    Robot robot = new Robot();
                    Point mousePos = MouseInfo.getPointerInfo().getLocation();
                    robot.mouseMove(mousePos.x, mousePos.y);
                    robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                    robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
                    System.out.println("Mouse click simulated at: (" + mousePos.x + ", " + mousePos.y + ")");
                } catch (AWTException e) {
                    e.printStackTrace();
                }
            }

        };
        timer2.scheduleAtFixedRate(clickTask, delay2, delay2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Clicker::new);
    }
}
