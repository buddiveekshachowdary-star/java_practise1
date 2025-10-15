import javax.swing.*;
import java.awt.event.*;

public class TextFieldExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("TextField Example");
        JTextField textField = new JTextField();
        textField.setBounds(100, 50, 200, 30);

        JButton button = new JButton("Show Text");
        button.setBounds(150, 100, 120, 40);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Text entered: " + textField.getText());
            }
        });

        frame.add(textField);
        frame.add(button);
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
