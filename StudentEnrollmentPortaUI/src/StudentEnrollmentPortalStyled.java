import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentEnrollmentPortalStyled extends JFrame {
    private String fullname;

    public StudentEnrollmentPortalStyled(String fullname) {
        this.fullname = fullname;

        setTitle("Student Enrollment Portal - Welcome " + fullname);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== Top Panel =====
        JPanel topPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(63, 81, 181),
                        getWidth(), getHeight(), new Color(92, 107, 192));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        topPanel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Welcome, " + fullname + " | Student Enrollment Portal (Admin)");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(Color.RED);
        logoutButton.setForeground(Color.WHITE);
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        topPanel.add(logoutButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // ===== Tabs =====
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("User Approvals", createUserApprovalPanel());
        tabs.addTab("Hospitals & Clinics", createHospitalPanel());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createUserApprovalPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("User Approval Section", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createHospitalPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Hospitals & Clinics Section", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
