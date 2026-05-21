
import com.formdev.flatlaf.intellijthemes.FlatDraculaIJTheme;

import javax.swing.*;

import java.awt.*;

import java.sql.*;

public class java extends JFrame {

    private JTextField txtUsername;

    private JPasswordField txtPassword;

    private Connection conn =
            config.getKoneksi();

    public java() {

        setTitle(
                "Login Admin - Museum Kanvas Pusaka"
        );

        setSize(400,280);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(
                new Color(43,43,43)
        );

        JLabel lblTitle = new JLabel(
                "🔒 Login Admin",
                SwingConstants.CENTER
        );

        lblTitle.setFont(
                new Font(
                        "JetBrains Mono",
                        Font.BOLD,
                        18
                )
        );

        lblTitle.setForeground(
                new Color(255,215,0)
        );

        lblTitle.setBounds(0,20,400,30);

        JLabel lblUsername =
                new JLabel("Username:");

        JLabel lblPassword =
                new JLabel("Password:");

        lblUsername.setForeground(Color.WHITE);

        lblPassword.setForeground(Color.WHITE);

        txtUsername = new JTextField();

        txtPassword = new JPasswordField();

        JButton btnLogin =
                new JButton("🔐 Login");

        btnLogin.setBackground(
                new Color(98,114,164)
        );

        btnLogin.setForeground(Color.WHITE);

        btnLogin.setFocusPainted(false);

        btnLogin.setBounds(140,170,120,35);

        lblUsername.setBounds(60,70,100,25);

        txtUsername.setBounds(160,70,180,25);

        lblPassword.setBounds(60,110,100,25);

        txtPassword.setBounds(160,110,180,25);

        add(lblTitle);

        add(lblUsername);

        add(txtUsername);

        add(lblPassword);

        add(txtPassword);

        add(btnLogin);

        btnLogin.addActionListener(
                e -> prosesLogin()
        );
    }

    private void prosesLogin() {

        String username =
                txtUsername.getText();

        String password =
                new String(
                        txtPassword.getPassword()
                );

        try {

            String sql =
                    "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login berhasil!"
                );

                dispose();

                new FormPembelianTiket()
                        .setVisible(true);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Username atau password salah!"
                );
            }

        } catch(SQLException ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Gagal koneksi database!"
            );
        }
    }

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    new FlatDraculaIJTheme()
            );

        } catch(Exception ex) {

            System.out.println(
                    "Gagal menerapkan tema!"
            );
        }

        SwingUtilities.invokeLater(
                () -> new java().setVisible(true)
        );
    }
}