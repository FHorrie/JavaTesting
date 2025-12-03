import javax.swing.*;
import java.awt.*;

public class DoubleBufferExample extends JPanel {
    private Image buffer;
    private Graphics bufferGraphics;

    @Override
    protected void paintComponent(Graphics g)
    {
        // g is the Graphics context
        super.paintComponent(g);

        if(buffer == null) {
            buffer = createImage(getWidth(), getHeight());
            bufferGraphics = buffer.getGraphics();
        }

        // Draw square
        bufferGraphics.setColor(Color.BLUE);
        bufferGraphics.fillRect(50,50,100,100);
        // Draw text
        bufferGraphics.setColor(Color.RED);
        bufferGraphics.drawString("Finian", 100, 100);

        g.drawImage(buffer, 0, 0, this);
    }

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Double buffer time");
        DoubleBufferExample panel = new DoubleBufferExample();
        frame.add(panel);
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}