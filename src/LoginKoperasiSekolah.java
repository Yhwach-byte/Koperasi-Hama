import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginKoperasiSekolah extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnMasuk;
    private JButton btnDaftar;
    private JCheckBox chkShowPassword;
    
    // Konfigurasi Database
    private static final String DB_URL = "jdbc:mysql://localhost:3306/koperasi";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";
    
    public LoginKoperasiSekolah() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Login Koperasi Sekolah");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel utama dengan background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(236, 240, 243));
        
        // Panel card putih
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(null);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBounds(40, 50, 370, 480);
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Icon
        JPanel iconPanel = new JPanel();
        iconPanel.setLayout(null);
        iconPanel.setBackground(new Color(30, 119, 190));
        iconPanel.setBounds(135, 30, 100, 100);
        iconPanel.setBorder(BorderFactory.createLineBorder(new Color(30, 119, 190), 50, true));
        
        JLabel iconLabel = new JLabel("🏛");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setBounds(25, 15, 50, 70);
        iconPanel.add(iconLabel);
        
        // Title
        JLabel lblTitle = new JLabel("Login Koperasi", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new Color(31, 58, 76));
        lblTitle.setBounds(50, 150, 270, 35);
        
        JLabel lblSubtitle = new JLabel("Sekolah", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblSubtitle.setForeground(new Color(31, 58, 76));
        lblSubtitle.setBounds(50, 185, 270, 35);
        
        // Username field
        txtUsername = new JTextField();
        txtUsername.setBounds(50, 245, 270, 45);
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(5, 40, 5, 10)
        ));
        
        JLabel userIcon = new JLabel("👤");
        userIcon.setBounds(60, 255, 30, 25);
        userIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        
        // Password field
        txtPassword = new JPasswordField();
        txtPassword.setBounds(50, 305, 270, 45);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(5, 40, 5, 40)
        ));
        
        JLabel lockIcon = new JLabel("🔒");
        lockIcon.setBounds(60, 315, 30, 25);
        lockIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
        
        // Show password checkbox
        chkShowPassword = new JCheckBox("👁");
        chkShowPassword.setBounds(285, 315, 30, 25);
        chkShowPassword.setBackground(Color.WHITE);
        chkShowPassword.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
        chkShowPassword.setBorderPainted(false);
        chkShowPassword.setFocusPainted(false);
        chkShowPassword.addActionListener(e -> {
            if (chkShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
            }
        });
        
        // Button Masuk
        btnMasuk = new JButton("Masuk");
        btnMasuk.setBounds(50, 370, 270, 45);
        btnMasuk.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnMasuk.setForeground(Color.WHITE);
        btnMasuk.setBackground(new Color(30, 119, 190));
        btnMasuk.setBorderPainted(false);
        btnMasuk.setFocusPainted(false);
        btnMasuk.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnMasuk.addActionListener(e -> login());
        
        // Button Daftar Akun Baru
        btnDaftar = new JButton("Daftar Akun Baru");
        btnDaftar.setBounds(50, 425, 270, 35);
        btnDaftar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnDaftar.setForeground(new Color(31, 58, 76));
        btnDaftar.setBackground(Color.WHITE);
        btnDaftar.setBorderPainted(false);
        btnDaftar.setFocusPainted(false);
        btnDaftar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnDaftar.addActionListener(e -> daftarAkun());
        
        // Add components to card panel
        cardPanel.add(iconPanel);
        cardPanel.add(lblTitle);
        cardPanel.add(lblSubtitle);
        cardPanel.add(userIcon);
        cardPanel.add(txtUsername);
        cardPanel.add(lockIcon);
        cardPanel.add(txtPassword);
        cardPanel.add(chkShowPassword);
        cardPanel.add(btnMasuk);
        cardPanel.add(btnDaftar);
        
        // Footer
        JLabel lblFooter = new JLabel("© 2025 Koperasi Sekolah", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFooter.setForeground(new Color(120, 120, 120));
        lblFooter.setBounds(40, 535, 370, 20);
        
        JLabel lblFooter2 = new JLabel("SMKN [Nama Sekolah Kamu]", SwingConstants.CENTER);
        lblFooter2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblFooter2.setForeground(new Color(120, 120, 120));
        lblFooter2.setBounds(40, 550, 370, 20);
        
        // Add to main panel
        mainPanel.add(cardPanel);
        mainPanel.add(lblFooter);
        mainPanel.add(lblFooter2);
        
        add(mainPanel);
        
        // Enter key listener
        txtPassword.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    login();
                }
            }
        });
    }
    
    private void login() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Username dan Password harus diisi!", 
                "Peringatan", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            String sql = "SELECT * FROM login WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                // Login berhasil, buka dashboard
                this.dispose();
                new DashboardKoperasi(username).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Username atau Password salah!", 
                    "Login Gagal", 
                    JOptionPane.ERROR_MESSAGE);
            }
            
            rs.close();
            stmt.close();
            conn.close();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error koneksi database: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void daftarAkun() {
        JOptionPane.showMessageDialog(this, 
            "Fitur Daftar Akun akan segera hadir!", 
            "Info", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new LoginKoperasiSekolah().setVisible(true);
        });
    }
}