import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
 
public class AnimationExample extends JPanel {
    private int x = 50;
    private Image buffer;
    private Graphics bufferGraphics;
 
    public AnimationExample() {
        Timer timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                x += 1;
                if (x > getWidth()) {
                    x = 0;
                }
                repaint();
            }
        });
        timer.start();
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(buffer == null) {
            buffer = createImage(getWidth(), getHeight());
            bufferGraphics = buffer.getGraphics();
        }

        bufferGraphics.setColor(Color.GREEN);
        bufferGraphics.fillOval(x, 50, 50, 50);

        g.drawImage(buffer, 0, 0, this);
    }
 
    public static void main(String[] args) {
        JFrame frame = new JFrame("Animation Example");
        AnimationExample panel = new AnimationExample();
        frame.add(panel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}