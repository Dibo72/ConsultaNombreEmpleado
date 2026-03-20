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

            String sql = "SELECT * FROM empleado WHERE NOMBRE LIKE '%" + c + "%'";//No ponemos ; ya que da error
            ResultSet rs = stmt.executeQuery(sql);

            while(rs.next()){
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                int salario = rs.getInt("salario");

                System.out.println(id + " " + nombre + " " + salario);
            }
            System.out.println();

            String promedio = "SELECT AVG(salario) as salario FROM empleado"; //le ponemos nombre a la columna para poder referenciarla en * mas facilmente
            ResultSet rs1 = stmt.executeQuery(promedio);

            while(rs1.next()){
                int salario1 = rs1.getInt("salario");//*
                System.out.println("Salario promedio: "  + salario1);
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}