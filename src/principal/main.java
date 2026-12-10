/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

import dao.clienteDAO;

public class main {

    public static void main(String[] args) {

        clienteDAO dao = new clienteDAO();

        dao.consultar();

    }
}