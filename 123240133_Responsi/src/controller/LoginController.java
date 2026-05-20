/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import connection.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import View.LoginView;
import View.MenuView;
/**
 *
 * @author Lab Informatika
 */
public class LoginController {
    LoginView view;
    Connection conn = koneksi.getConnection();
    public LoginController(LoginView view){
        this.view = view;
    }
    public void login(){
        try {
            String username = view.getTxtUsername().getText();
            String password = new String(view.getTxtPassword().getPassword());
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Username dan Password Wajib di Isi!");
                return;
            }
            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, "Login Berhasil");
                MenuView menu = new MenuView(username);
                menu.setVisible(true);
                view.dispose();
            } else{
                JOptionPane.showMessageDialog(null, "Usernname Atau Password Salah");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error:" + e.getMessage());
            System.out.println(e.getMessage());
        }
    }
}
