import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    final int WIDTH = 800;
    final int HEIGHT = 600;

    Timer timer;

    Bird bird;

    ArrayList<Pipe> pipes;

    boolean gameOver = false;

    int score = 0;

    public GamePanel() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(120, 200, 255));

        bird = new Bird();

        pipes = new ArrayList<>();

        pipes.add(new Pipe(600));
        pipes.add(new Pipe(900));
        pipes.add(new Pipe(1200));

        addKeyListener(this);
        setFocusable(true);

        timer = new Timer(20, this);
    }

    public void startGame() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            bird.update();

            for (Pipe pipe : pipes) {

                pipe.update();

                if (!pipe.scored && pipe.x + pipe.width < bird.x) {
                    score++;
                    pipe.scored = true;
                }

                if (bird.getBounds().intersects(pipe.topRect()) ||
                        bird.getBounds().intersects(pipe.bottomRect())) {

                    gameOver = true;
                }
            }

            if (bird.y < 0 || bird.y > HEIGHT) {
                gameOver = true;
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        bird.draw(g);

        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, 20, 40);

        if (gameOver) {

            g.setColor(Color.RED);

            g.setFont(new Font("Arial", Font.BOLD, 48));

            g.drawString("GAME OVER", 220, 250);

            g.setFont(new Font("Arial", Font.BOLD, 24));

            g.drawString("Press R to Restart", 250, 300);
        }
    }

    void restart() {

        bird.reset();

        pipes.clear();

        pipes.add(new Pipe(600));
        pipes.add(new Pipe(900));
        pipes.add(new Pipe(1200));

        score = 0;

        gameOver = false;
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {

            if (!gameOver)
                bird.flap();
        }

        if (e.getKeyCode() == KeyEvent.VK_R) {

            if (gameOver)
                restart();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}