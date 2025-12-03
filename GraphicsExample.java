import javax.swing.*;
import java.awt.*;

public class GraphicsExample extends JPanel {
    @Override
    protected void paintComponent(Graphics g)
    {
        // g is the Graphics context
        super.paintComponent(g);

        // Draw a line
        g.drawLine(50, 50, 200, 50);
        // Draw a rectangle
        g.drawRect(50, 100, 150, 100);
        // Draw an oval
        g.drawOval(50, 250, 150, 100);
    
        // Draw text
        g.drawString("Finian", 50, 50);
    }

    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Finian's first time");
        GraphicsExample panel = new GraphicsExample();
        frame.add(panel);
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
