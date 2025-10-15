import javax.swing.JFrame;

public class SimpleFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("My First Swing App"); // Create JFrame
        frame.setSize(400, 300); // Set size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close app on exit
        frame.setVisible(true); // Make visible
    }
}
