import java.awt.*;

public class Bird {

    int x = 100;
    int y = 250;

    int width = 30;
    int height = 30;

    double velocity = 0;

    final double gravity = 0.6;
    final double flapPower = -10;

    public void update() {
        velocity += gravity;
        y += velocity;
    }

    public void flap() {
        velocity = flapPower;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, width, height);

        g.setColor(Color.BLACK);
        g.fillOval(x + 18, y + 8, 5, 5);
    }

    public void reset() {
        y = 250;
        velocity = 0;
    }
}