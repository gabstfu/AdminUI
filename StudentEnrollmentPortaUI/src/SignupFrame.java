import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SignupFrame extends JFrame {
    private JTextField fullnameField, usernameField;
    private JPasswordField passwordField;

    public SignupFrame() {
        setTitle("Student Portal - Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        mainPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        JLabel fullnameLabel = new JLabel("Full Name:");
        fullnameField = new JTextField();

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton signupButton = new JButton("Sign Up");
        signupButton.setBackground(new Color(63, 81, 181));
        signupButton.setForeground(Color.WHITE);

        JButton loginRedirectButton = new JButton("Already have an account? Login");

        mainPanel.add(fullnameLabel);
        mainPanel.add(fullnameField);
        mainPanel.add(usernameLabel);
        mainPanel.add(usernameField);
        mainPanel.add(passwordLabel);
        mainPanel.add(passwordField);
        mainPanel.add(signupButton);
        mainPanel.add(loginRedirectButton);

        add(mainPanel, BorderLayout.CENTER);

        // Signup action
        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String fullname = fullnameField.getText();
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (fullname.isEmpty() || username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(SignupFrame.this, "All fields are required!");
                    return;
                }

                try (Connection conn = DBConnection.getConnection()) {
                    String sql = "INSERT INTO users(fullname, username, password) VALUES (?, ?, ?)";
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, fullname);
                    ps.setString(2, username);
                    ps.setString(3, password);
                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(SignupFrame.this, "Signup successful! Please login.");
                    dispose();
                    new LoginFrame().setVisible(true);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(SignupFrame.this, "Error: " + ex.getMessage());
                }
            }
        });

        // Redirect to Login
        loginRedirectButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    public static void main(String[] args) {
        new SignupFrame().setVisible(true);
    }
}
