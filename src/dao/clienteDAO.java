/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import modelo.cliente;

public class clienteDAO {

    public boolean insertar(cliente cliente) {

        String sql = "INSERT INTO clientes "
                + "(Nombre, Documento, Telefono, Direccion, Correo, idUsuarios) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {

            Connection con = conexion.conectar();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getDocumento());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getDireccion());
            ps.setString(5, cliente.getCorreo());
            ps.setInt(6, cliente.getIdUsuarios());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e.getMessage());

            return false;
        }
    }
    public void consultar() {

    String sql = "SELECT * FROM clientes";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps =
                con.prepareStatement(sql);

        var rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println(
                    rs.getInt("idClientes")
                    + " | "
                    + rs.getString("Nombre")
                    + " | "
                    + rs.getString("Documento")
            );
        }

    } catch (Exception e) {

        System.out.println(e.getMessage());

    }
}
    public boolean actualizar(int idCliente, String nuevoTelefono) {

    String sql =
    "UPDATE clientes SET Telefono = ? WHERE idClientes = ?";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, nuevoTelefono);
        ps.setInt(2, idCliente);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println(e.getMessage());

        return false;
    }
}
    public boolean eliminar(int idCliente) {

    String sql =
    "DELETE FROM clientes WHERE idClientes = ?";

    try {

        Connection con = conexion.conectar();

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setInt(1, idCliente);

        ps.executeUpdate();

        return true;

    } catch (Exception e) {

        System.out.println(e.getMessage());

        return false;
    }
}
}