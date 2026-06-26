package petshop;


import java.sql.Connection;
import java.sql.DriverManager;

public class Koneksi {

    private static Connection koneksi;

    public static Connection getKoneksi() {

        try {

            if(koneksi == null){

                String url =
                "jdbc:mysql://localhost:3306/petshop";

                String user = "root";
                String pass = "123456";
                
                Class.forName("com.mysql.cj.jdbc.Driver");

                koneksi =
                DriverManager.getConnection(
                        url,user,pass);
            }

        } catch(Exception e){

            System.out.println(
                    "Koneksi gagal : "
                    + e.getMessage());
        }

        return koneksi;
    }
}