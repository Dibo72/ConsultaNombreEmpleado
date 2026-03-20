package org.example;

import java.util.Scanner;
import java.sql.*;
public class ConsultaNombreEmpleado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try(Connection conn = DriverManager.getConnection(
                DBConfig.getUrl(),
                DBConfig.getUser(),
                DBConfig.getPassword());
                Statement stmt =conn.createStatement()){

            System.out.println("Introduce la letra a buscar:");
            char c = sc.next().charAt(0);

            String sql = "SELECT * FROM empleado WHERE NOMBRE LIKE '%" + c + "%'";
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int salario = rs.getInt("salario");

                System.out.println(id + " " + nombre + " " + salario);
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}