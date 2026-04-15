package tiendaamazon.dao;

import tiendaamazon.dto.ArticuloDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * @author gomes 
 */
public class ArticuloDAO extends ConexionBD {
    private final static String SQL_INSERT = "INSERT INTO articulo (nombre, descripcion, existencias, precio) VALUES (?, ?, ?, ?)";
    private final static String SQL_UPDATE = "UPDATE articulo SET nombre = ?, descripcion = ?, existencias = ?, precio = ? WHERE idarticulo = ?";
    private final static String SQL_DELETE = "DELETE FROM articulo WHERE idarticulo = ?";
    private final static String SQL_SELECT = "SELECT * FROM articulo WHERE nombre = ?"; 
    private final static String SQL_SELECTALL = "SELECT * FROM articulo";

    public ArticuloDAO() {
        super();
    }

    public void agregar(ArticuloDTO articulo) throws Exception {
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_INSERT); 
        ps.setString(1, articulo.getNombre());
        ps.setString(2, articulo.getDescripcion());
        ps.setInt(3, articulo.getExistencias());
        ps.setDouble(4, articulo.getPrecio());
        ps.executeUpdate();
        cerrar(ps);
    }

    public void actualizar(ArticuloDTO articulo) throws Exception {
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_UPDATE);
        ps.setString(1, articulo.getNombre());
        ps.setString(2, articulo.getDescripcion());
        ps.setInt(3, articulo.getExistencias());
        ps.setDouble(4, articulo.getPrecio());
        ps.setInt(5, articulo.getIdarticulo());
        ps.executeUpdate();
        cerrar(ps);
    }

    public void eliminar(ArticuloDTO articulo) throws Exception {
        PreparedStatement ps = null;
        ps = conn.prepareStatement(SQL_DELETE);
        ps.setInt(1, articulo.getIdarticulo());
        ps.executeUpdate();
        cerrar(ps);
    }

    public ArticuloDTO buscar(ArticuloDTO articulo) throws Exception {
        PreparedStatement ps = null;
        ResultSet rs = null;
        ps = conn.prepareStatement(SQL_SELECT);
        ps.setString(1, articulo.getNombre());
        rs = ps.executeQuery();
        
        if (rs.next()) {
            articulo.setIdarticulo(rs.getInt("idarticulo"));
            articulo.setNombre(rs.getString("nombre"));
            articulo.setDescripcion(rs.getString("descripcion"));
            articulo.setExistencias(rs.getInt("existencias"));
            articulo.setPrecio(rs.getDouble("precio"));
        } else {
            return null;
        }
        return articulo;
    }

    public List<ArticuloDTO> listarCompleto() throws Exception {
        List<ArticuloDTO> lista = new ArrayList<>();
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArticuloDTO articulo;
        ps = conn.prepareStatement(SQL_SELECTALL);
        rs = ps.executeQuery();

        while (rs.next()) {
            articulo = new ArticuloDTO();
            articulo.setIdarticulo(rs.getInt("idarticulo"));
            articulo.setNombre(rs.getString("nombre"));
            articulo.setDescripcion(rs.getString("descripcion"));
            articulo.setExistencias(rs.getInt("existencias"));
            articulo.setPrecio(rs.getDouble("precio"));
            lista.add(articulo);
        }
        return lista;
    }
} 
    
