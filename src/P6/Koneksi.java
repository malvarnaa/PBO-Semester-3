
package P6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {

    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/db_datamhs?zeroDateTimeBehavior=CONVERT_TO_NULL";
        String user = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi database berhasil!");

            return conn;

        } catch (ClassNotFoundException e) {

            JOptionPane.showMessageDialog(
                null,
                "MySQL Connector/J belum terpasang!\n" + e.getMessage()
            );

            e.printStackTrace();
            return null;

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                null,
                "Koneksi database gagal!\nPenyebab: " + e.getMessage()
            );

            e.printStackTrace();
            return null;
        }
    }
}
