package com.milan.game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class App {
    private static char turn = 'X';
    private static JButton[][] grid = new JButton[3][3];
    private static JFrame window;

    public static void main(String[] args) {
        window = new JFrame("Tic Tac Toe");
        window.setSize(400, 400);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                JButton btn = new JButton("");
                btn.setFont(new Font("Arial", Font.BOLD, 60));
                grid[i][j] = btn;
                final int r = i;
                final int c = j;
                
                btn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (grid[r][c].getText().equals("")) {
                            grid[r][c].setText(String.valueOf(turn));
                            if (checkWin()) {
                                JOptionPane.showMessageDialog(window, turn + " Wins!");
                                reset();
                            } else if (isFull()) {
                                JOptionPane.showMessageDialog(window, "Draw!");
                                reset();
                            } else {
                                turn = (turn == 'X') ? 'O' : 'X';
                            }
                        }
                    }
                });
                window.add(btn);
            }
        }
        window.setVisible(true);
    }

    private static boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (check(i, 0, i, 1, i, 2)) return true;
            if (check(0, i, 1, i, 2, i)) return true;
        }
        if (check(0, 0, 1, 1, 2, 2)) return true;
        if (check(0, 2, 1, 1, 2, 0)) return true;
        return false;
    }

    private static boolean check(int r1, int c1, int r2, int c2, int r3, int c3) {
        String s1 = grid[r1][c1].getText();
        String s2 = grid[r2][c2].getText();
        String s3 = grid[r3][c3].getText();
        return !s1.equals("") && s1.equals(s2) && s2.equals(s3);
    }

    private static boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j].getText().equals("")) return false;
            }
        }
        return true;
    }

    private static void reset() {
        turn = 'X';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j].setText("");
            }
        }
    }
}