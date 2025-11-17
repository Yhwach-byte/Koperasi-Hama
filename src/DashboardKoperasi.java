import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardKoperasi extends JFrame {
    private String username;
    
    public DashboardKoperasi(String username) {
        this.username = username;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Koperasi Sekolah - Dashboard");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel utama
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(236, 240, 243));
        
        // Header/Title
        JLabel lblTitle = new JLabel("Koperasi Sekolah", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblTitle.setForeground(new Color(30, 119, 190));
        lblTitle.setBounds(50, 40, 400, 45);
        
        // Icon Koperasi
        JPanel iconPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Draw circle border
                g2d.setColor(new Color(30, 119, 190));
                g2d.setStroke(new BasicStroke(4));
                g2d.drawOval(5, 5, 120, 120);
                
                // Draw people icon (simplified)
                g2d.setColor(new Color(30, 119, 190));
                // Center person (bigger)
                g2d.fillOval(50, 30, 30, 30);
                g2d.fillArc(40, 55, 50, 40, 0, 180);
                
                // Left person
                g2d.fillOval(20, 45, 20, 20);
                g2d.fillArc(15, 62, 30, 30, 0, 180);
                
                // Right person
                g2d.fillOval(90, 45, 20, 20);
                g2d.fillArc(85, 62, 30, 30, 0, 180);
            }
        };
        iconPanel.setBounds(175, 110, 130, 130);
        iconPanel.setBackground(Color.WHITE);
        
        // Button Tabel Barang
        JButton btnBarang = createMenuButton("📦 Tabel Barang", new Color(30, 119, 190), 270);
        btnBarang.addActionListener(e -> openTabelBarang());
        
        // Button Tabel Transaksi
        JButton btnTransaksi = createMenuButton("💰 Tabel Transaksi", new Color(52, 168, 83), 370);
        btnTransaksi.addActionListener(e -> openTabelTransaksi());
        
        // Button Tabel Anggota
        JButton btnAnggota = createMenuButton("👥 Tabel Anggota", new Color(66, 133, 244), 470);
        btnAnggota.addActionListener(e -> openTabelAnggota());
        
        // Button Keluar
        JButton btnKeluar = new JButton("Keluar");
        btnKeluar.setBounds(75, 580, 350, 50);
        btnKeluar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnKeluar.setForeground(new Color(30, 119, 190));
        btnKeluar.setBackground(Color.WHITE);
        btnKeluar.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 2));
        btnKeluar.setFocusPainted(false);
        btnKeluar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnKeluar.addActionListener(e -> logout());
        
        // Hover effects untuk button keluar
        btnKeluar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnKeluar.setBackground(new Color(245, 245, 245));
            }
            public void mouseExited(MouseEvent e) {
                btnKeluar.setBackground(Color.WHITE);
            }
        });
        
        // Add components
        mainPanel.add(lblTitle);
        mainPanel.add(iconPanel);
        mainPanel.add(btnBarang);
        mainPanel.add(btnTransaksi);
        mainPanel.add(btnAnggota);
        mainPanel.add(btnKeluar);
        
        add(mainPanel);
    }
    
    private JButton createMenuButton(String text, Color bgColor, int yPos) {
        JButton btn = new JButton(text);
        btn.setBounds(75, yPos, 350, 70);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setForeground(Color.WHITE);
        btn.setBackground(bgColor);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(15);
        btn.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
        
        // Hover effect
        Color originalColor = bgColor;
        Color hoverColor = bgColor.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(originalColor);
            }
        });
        
        return btn;
    }
    
    private void openTabelBarang() {
        new TabelBarang().setVisible(true);
    }
    
    private void openTabelTransaksi() {
        new TabelTransaksi().setVisible(true);
    }
    
    private void openTabelAnggota() {
        new TabelAnggota().setVisible(true);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Apakah Anda yakin ingin keluar?",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
            new LoginKoperasiSekolah().setVisible(true);
        }
    }
}


// ========== TABEL BARANG ==========
class TabelBarang extends JFrame {
    private JTable table;
    private JTextField txtKode, txtNama, txtHarga, txtStok;
    
    public TabelBarang() {
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Tabel Barang");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Header
        JLabel lblTitle = new JLabel("📦 Data Barang");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Kode Barang", "Nama Barang", "Harga", "Stok"};
        table = new JTable(new javax.swing.table.DefaultTableModel(columns, 0));
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Input"));
        
        formPanel.add(new JLabel("Kode Barang:"));
        txtKode = new JTextField();
        formPanel.add(txtKode);
        
        formPanel.add(new JLabel("Nama Barang:"));
        txtNama = new JTextField();
        formPanel.add(txtNama);
        
        formPanel.add(new JLabel("Harga:"));
        txtHarga = new JTextField();
        formPanel.add(txtHarga);
        
        formPanel.add(new JLabel("Stok:"));
        txtStok = new JTextField();
        formPanel.add(txtStok);
        
        JButton btnTambah = new JButton("Tambah");
        JButton btnHapus = new JButton("Hapus");
        formPanel.add(btnTambah);
        formPanel.add(btnHapus);
        
        mainPanel.add(formPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void loadData() {
        // TODO: Load dari database
        // Contoh data dummy
        javax.swing.table.DefaultTableModel model = 
            (javax.swing.table.DefaultTableModel) table.getModel();
        model.addRow(new Object[]{"BRG001", "Pensil 2B", "3000", "100"});
        model.addRow(new Object[]{"BRG002", "Buku Tulis", "5000", "50"});
    }
}


// ========== TABEL TRANSAKSI ==========
class TabelTransaksi extends JFrame {
    private JTable table;
    
    public TabelTransaksi() {
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Tabel Transaksi");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblTitle = new JLabel("💰 Data Transaksi");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        String[] columns = {"ID Transaksi", "Tanggal", "Kode Barang", "Jumlah", "Total"};
        table = new JTable(new javax.swing.table.DefaultTableModel(columns, 0));
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void loadData() {
        // TODO: Load dari database
        javax.swing.table.DefaultTableModel model = 
            (javax.swing.table.DefaultTableModel) table.getModel();
        model.addRow(new Object[]{"TRX001", "2025-11-12", "BRG001", "5", "15000"});
    }
}


// ========== TABEL ANGGOTA ==========
class TabelAnggota extends JFrame {
    private JTable table;
    
    public TabelAnggota() {
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("Tabel Anggota");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel lblTitle = new JLabel("👥 Data Anggota");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        String[] columns = {"ID Anggota", "Nama", "Kelas", "No. Telp", "Alamat"};
        table = new JTable(new javax.swing.table.DefaultTableModel(columns, 0));
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void loadData() {
        // TODO: Load dari database
        javax.swing.table.DefaultTableModel model = 
            (javax.swing.table.DefaultTableModel) table.getModel();
        model.addRow(new Object[]{"AGT001", "Budi Santoso", "XII RPL 1", "08123456789", "Jakarta"});
    }
}