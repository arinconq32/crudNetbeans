/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pruebap;

/**
 *
 * @author angel
 */
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PruebaP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String usuario="root";
        String password="";
        String url="jdbc:mysql://localhost/adso";
        Connection conexion;
        Statement statement;
        ResultSet rs;
                
        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(PruebaP.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            conexion=DriverManager.getConnection(url,usuario,password);
            statement=conexion.createStatement();//Creo la conexion
            rs=statement.executeQuery("SELECT* FROM clientes");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //INSERTAR DATOS
            statement.executeUpdate("INSERT INTO clientes VALUES(168,'Daniela','Perez')");//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM clientes");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //ACTUALIZAR DATOS
            statement.executeUpdate("UPDATE clientes SET Nombre='Julian' WHERE id=12");//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM clientes");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
            //ELIMINAR DATOS
            statement.executeUpdate("DELETE FROM clientes WHERE id=167");//sentencia para insertar en SQL
            System.out.println("");
            rs=statement.executeQuery("SELECT* FROM clientes");// Si encuentro la conexión me permita realizar consulta
            rs.next();//usar metodo para ver el contenido de la BD
            do{
                System.out.println(rs.getInt("id")+":"+rs.getString("Nombre")+" "+rs.getString("Apellido"));//Que muestre la informacion de la tabla
            }while (rs.next());
            
        } catch (SQLException ex) {
            Logger.getLogger(PruebaP.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}