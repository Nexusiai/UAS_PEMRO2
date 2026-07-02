package uas_pem2;

import javax.swing.JComboBox;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class ComboHelper {
    public static void fillComboBox(JComboBox<String> comboBox) {
        comboBox.removeAllItems();
        try {
            String sql = "SELECT nama_item FROM menu_items ORDER BY nama_item ASC";
            Connection conn = DbConfig.configDB();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()) {
                comboBox.addItem(rs.getString("nama_item"));
            }
        } catch (Exception e) {
            System.err.println("Gagal memuat ComboBox: " + e.getMessage());
        }
    }
}