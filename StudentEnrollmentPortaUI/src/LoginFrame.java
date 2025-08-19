import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("Student Portal - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        mainPanel.setBorder(new EmptyBorder(40, 50, 40, 50));

        JLabel usernameLabel = new JLabel("Username:");
        usernameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(63, 81, 181));
        loginButton.setForeground(Color.WHITE);

        JButton signupRedirectButton = new JButton("Don't have an account? Sign Up");

        mainPanel.add(usernameLabel);
        mainPanel.add(usernameField);
        mainPanel.add(passwordLabel);
        mainPanel.add(passwordField);
        mainPanel.add(loginButton);
        mainPanel.add(signupRedirectButton);

        add(mainPanel, BorderLayout.CENTER);

        // Login Action
        loginButton.addActionListener((ActionEvent e) -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            try (Connection conn = DBConnection.getConnection()) {
                String sql = "SELECT fullname FROM users WHERE username=? AND password=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    String fullname = rs.getString("fullname");
                    JOptionPane.showMessageDialog(LoginFrame.this, "Login successful!");
                    dispose();
                    new StudentEnrollmentPortalStyled(fullname).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Invalid username or password!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(LoginFrame.this, "Error: " + ex.getMessage());
            }
        });

        // Redirect to Signup
        signupRedirectButton.addActionListener(e -> {
            dispose();
            new SignupFrame().setVisible(true);
        });
    }
}
