import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField screen;

    double first = 0;
    String op = "";
    boolean newInput = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(280, 380);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        screen = new JTextField("0");
        screen.setFont(new Font("Arial", Font.BOLD, 22));
        screen.setHorizontalAlignment(JTextField.RIGHT);
        screen.setEditable(false);
        add(screen, BorderLayout.NORTH);

        JPanel keys = new JPanel();
        keys.setLayout(new GridLayout(5, 4, 5, 5));

        String[] k = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String s : k) {
            JButton b = new JButton(s);
            b.setFont(new Font("Arial", Font.BOLD, 17));
            b.addActionListener(this);
            keys.add(b);
        }

        add(keys, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if (s.charAt(0) >= '0' && s.charAt(0) <= '9') {
            if (newInput) {
                screen.setText(s);
                newInput = false;
            } else {
                screen.setText(screen.getText() + s);
            }
            return;
        }

        if (s.equals(".")) {
            if (!screen.getText().contains(".")) {
                screen.setText(screen.getText() + ".");
            }
            return;
        }

        if (s.equals("C")) {
            screen.setText("0");
            first = 0;
            op = "";
            newInput = true;
            return;
        }

        if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
            first = Double.parseDouble(screen.getText());
            op = s;
            newInput = true;
            return;
        }

        if (s.equals("=")) {
            double second = Double.parseDouble(screen.getText());
            double ans = 0;

            if (op.equals("+")) ans = first + second;
            else if (op.equals("-")) ans = first - second;
            else if (op.equals("*")) ans = first * second;
            else if (op.equals("/")) {
                if (second == 0) {
                    JOptionPane.showMessageDialog(this, "Error: Division by zero");
                    return;
                }
                ans = first / second;
            }

            screen.setText(ans + "");
            newInput = true;
        }
    }

    public static void main(String[] args) {
        new Calculator().setVisible(true);
    }
}
