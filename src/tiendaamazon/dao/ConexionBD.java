package tiendaamazon.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Martes
 */
public class ConexionBD {
    protected Connection conn;

    public ConexionBD() {
        String driver = "com.mysql.cj.jdbc.Driver"; 
        String usuario = "tiendaamazonuser";
        String contrasena = "tiendaamazon";
        
        String baseDatos = "tiendaamazon";
        String url = "jdbc:mysql://localhost:3306/" + baseDatos;

        try {
            Class.forName(driver); 
            
            conn = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("Conexion exitosa a la base de datos: " + baseDatos);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontro el driver JDBC. " + e); 
        } catch (SQLException e) {
            System.out.println("Error de SQL al conectar: " + e); 
        }
    }

    protected void cerrar(PreparedStatement stm) throws Exception {
        if (stm != null) {
            stm.close(); 
        }
    }

    protected void cerrar(ResultSet rst) throws Exception {
        if (rst != null) {
            rst.close(); 
        }
    }
}
