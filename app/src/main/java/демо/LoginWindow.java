package демо;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginWindow extends JFrame {
    JTextField login = new JTextField(15);
    JPasswordField pass = new JPasswordField(15);
    
    public LoginWindow() {
        setTitle("Вход");
        setLayout(new GridLayout(4, 2));
        add(new JLabel("Логин:")); 
        add(login);
        add(new JLabel("Пароль:")); 
        add(pass);
        
        JButton btnLogin = new JButton("Войти");
        btnLogin.addActionListener(e -> login());
        add(btnLogin);
        
        JButton btnGuest = new JButton("Гость");
        //btnGuest.addActionListener(e -> openMain(false));
        add(btnGuest);
        
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    
    void login() {
        try {
            PreparedStatement ps = Main.conn.prepareStatement(
                "SELECT role FROM Users WHERE login=? AND password=?");
            ps.setString(1, login.getText());
            ps.setString(2, pass.getText());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String role = rs.getString("role");
               // openMain(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Ошибка входа");
            }
        } catch (Exception e) { 
            e.printStackTrace(); 
        }
    }
    
    /*void openMain(boolean authenticated) {
        new ProductWindow().setVisible(true);
        if (authenticated) {
            // You can pass user role or other info to ProductWindow if needed
            // For example: new ProductWindow(role).setVisible(true);
        } else {
            // Guest mode
        }
        dispose(); // Optional: close login window after opening main window
    } /* */
}