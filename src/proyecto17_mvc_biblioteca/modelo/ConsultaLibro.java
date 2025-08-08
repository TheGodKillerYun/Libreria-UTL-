    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto17_mvc_biblioteca.modelo;

import java.sql.Connection;
import java.sql.*;
import java.sql.PreparedStatement;

/**
 *
 * @author thego
 */
public class ConsultaLibro extends Conexion{
    
    public boolean registrar(Libro libro){
        
        Connection con = getConexion();
        
        String sql = "INSERT INTO libros(isbn,titulo,autor,editorial,stock) VALUES(?,?,?,?,?)";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getEditorial());
            ps.setInt(5, libro.getStock());
            ps.execute();
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
    
     public boolean buscar(Libro libro){
        
        Connection con = getConexion();
        ResultSet rs = null;
        
        String sql = "SELECT * FROM libros WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            rs = ps.executeQuery();
            
            if(rs.next()){
                libro.setIsbn(rs.getString("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setEditorial(rs.getString("editorial"));
                libro.setStock(Integer.parseInt(rs.getString("stock")));
            }
            
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
     
    public boolean modificar(Libro libro){
        
        Connection con = getConexion();
        
        String sql = "UPDATE libros SET titulo=? ,autor=? , editorial=?, stock=? WHERE isbn = ?";
        
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getEditorial());
            ps.setInt(4, libro.getStock());
            ps.setString(5, libro.getIsbn());
            ps.execute();
            return true;
            
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
        
    public boolean eliminar(Libro libro){

        Connection con = getConexion();

        String sql = "DELETE FROM libros WHERE isbn = ?";

        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, libro.getIsbn());
            ps.execute();
            libro.setTitulo(null);
            libro.setAutor(null);
            libro.setEditorial(null);
            libro.setStock(0);
            return true;

        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
    }
}
