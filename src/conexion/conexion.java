/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/mydb";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "NuevaClave123!";

    public static Connection conectar() {

        try {

            Connection con =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD);

            System.out.println("Conexion Exitosa");

            return con;

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            return null;

        }
    }
}