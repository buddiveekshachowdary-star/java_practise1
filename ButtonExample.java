import javax.swing.JButton;
import javax.swing.JFrame;

public class ButtonExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Button Example");
        JButton button = new JButton("Click Me"); // Create button
        button.setBounds(150, 100, 100, 40); // Set position and size

        frame.add(button); // Add button to frame
        frame.setSize(400, 300);
        frame.setLayout(null); // Use no layout manager
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
