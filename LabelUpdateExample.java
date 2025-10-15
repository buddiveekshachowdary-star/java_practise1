import javax.swing.*;
import java.awt.event.*;

public class LabelUpdateExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Label Update Example");

        JLabel label = new JLabel("Click the button");
        label.setBounds(150, 50, 200, 30);

        JButton button = new JButton("Click Me");
        button.setBounds(150, 100, 100, 40);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                label.setText("Hello, Swing!");
            }
        });

        frame.add(label);
        frame.add(button);
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
