/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoev1;

/**
 *
 * @author Gustavo
 */
import java.sql.*;
public class ProyectoEV1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String usuario = "root";
        String password = "admin";
        String url = "jdbc:mysql://localhost:3306/serv";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.getLogger(ProyectoEV1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        try {
            conexion=DriverManager.getConnection(url,usuario,password);
            statement=conexion.createStatement();
            rs=statement.executeQuery("SELECT * FROM PINTURAS");
            rs.next();
            do{
                System.out.println(rs.getString("idPinturas")+":"+rs.getString("Nombre_Pintura"));
            }while (rs.next());
            
            //Insert
            statement.executeUpdate("INSERT INTO PINTURAS VALUE('#40E0D0','Turquesa brillante', 'Tipo 1')");
            System.out.println("");
            rs=statement.executeQuery("SELECT * FROM PINTURAS");
            rs.next();
            do{
                System.out.println(rs.getString("idPinturas")+":"+rs.getString("Nombre_Pintura"));
            }while (rs.next());
            
            //Update
            statement.executeUpdate("UPDATE pinturas SET Tipo='Tipo 2' WHERE idPinturas='#9966CC'");
            System.out.println("");
            rs=statement.executeQuery("SELECT * FROM PINTURAS");
            rs.next();
            do{
                System.out.println(rs.getString("idPinturas")+":"+rs.getString("Nombre_Pintura"));
            }while (rs.next());
            
        } catch (SQLException ex) {
            System.getLogger(ProyectoEV1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}
