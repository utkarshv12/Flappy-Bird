import java.awt.*;
import java.util.Random;

public class Pipe {

    int x;
    int width = 70;

    int gap = 170;

    int topHeight;

    boolean scored = false;

    Random random = new Random();

    public Pipe(int startX) {
        x = startX;
        randomize();
    }

    void randomize() {
        topHeight = 50 + random.nextInt(250);
    }

    public void update() {

        x -= 5;

        if (x + width < 0) {
            x = 800;
            scored = false;
            randomize();
        }
    }

    public Rectangle topRect() {
        return new Rectangle(x, 0, width, topHeight);
    }

    public Rectangle bottomRect() {
        return new Rectangle(
                x,
                topHeight + gap,
                width,
                600 - (topHeight + gap)
        );
    }

    public void draw(Graphics g) {

        g.setColor(Color.GREEN);

        g.fillRect(x, 0, width, topHeight);

        g.fillRect(
                x,
                topHeight + gap,
                width,
                600 - (topHeight + gap)
        );
    }
}