import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;

public class snakegame extends JPanel implements ActionListener, KeyListener {

    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    Tile snakeHead;

    // direction: (0, -1) = up, (0, 1) = down, (1, 0) = right, (-1, 0) = left
    int velocityX = 0;
    int velocityY = 0;

    Timer timer;

    snakegame(int boardWidth, int boardHeight) {
        this.boardHeight = boardHeight;
        this.boardWidth = boardWidth;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.black);

        snakeHead = new Tile(5, 5);

        // Timer calls actionPerformed every 100ms
        timer = new Timer(100, this);
        timer.start();

        setFocusable(true);
        addKeyListener(this);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        g.setColor(Color.green);
        g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);
    }

    // This updates game logic every tick
    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    public void move() {
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        // simple boundary check (snake stops at wall)
        if (snakeHead.x < 0)
            snakeHead.x = 0;
        if (snakeHead.x * tileSize >= boardWidth)
            snakeHead.x = (boardWidth / tileSize) - 1;
        if (snakeHead.y < 0)
            snakeHead.y = 0;
        if (snakeHead.y * tileSize >= boardHeight)
            snakeHead.y = (boardHeight / tileSize) - 1;
    }

    // Keyboard input
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
            velocityX = 0;
            velocityY = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
            velocityX = 0;
            velocityY = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
            velocityX = -1;
            velocityY = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
            velocityX = 1;
            velocityY = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    // Run game inside JFrame
    public static void main(String[] args) {
        int boardWidth = 600;
        int boardHeight = 600;

        JFrame frame = new JFrame("Snake Game");
        snakegame gamePanel = new snakegame(boardWidth, boardHeight);

        frame.add(gamePanel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}