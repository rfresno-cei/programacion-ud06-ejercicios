package dao;

import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductoDAO {
    private String url = "jdbc:sqlite:ud6.sqlite3";

    public void insertarProducto(Producto p) {
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "insert into productos (nombre, categoria, precio, stock) " +
                    "values (?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getNombre());
            pstmt.setString(2, p.getCategoria());
            pstmt.setDouble(3, p.getPrecio());
            pstmt.setInt(4, p.getStock());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void actualizarProducto(Producto p, int id) {
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "update productos set nombre = ?, categoria = ?, precio = ?, " +
                    "stock = ? where id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getNombre());
            pstmt.setString(2, p.getCategoria());
            pstmt.setDouble(3, p.getPrecio());
            pstmt.setInt(4, p.getStock());
            pstmt.setInt(5, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminarProducto(int id) {
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "delete from productos where id = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public List<Producto> obtenerProductos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                Producto p = new Producto(nombre, categoria, precio, stock);
                productos.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return productos;
    }

    public Map<String, Double> obtenerSoloNombreYPrecio() {
        Map<String, Double> productos = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select nombre, precio from productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                double precio = rs.getDouble("precio");
                productos.put(nombre, precio);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return productos;
    }

    public List<Producto> obtenerElectronica() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from productos where categoria = 'Electrónica'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String categoria = rs.getString("categoria");
                double precio = rs.getDouble("precio");
                int stock = rs.getInt("stock");
                Producto p = new Producto(nombre, categoria, precio, stock);
                productos.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return productos;
    }

    // Apartado g: select * from productos where precio > 100
    // Apartado h: select * from productos where stock < 10
    // Apartado i: select * from productos where nombre like '%a%' or 'A%'
    // Apartado j: select * from productos order by precio asc
    // Apartado k: select * from productos order by stock desc
    // Apartado l: select * from productos order by precio desc limit 3

    public double obtenerMediaPrecio() {
        double precio = 0.0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select avg(precio) as media from productos";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                precio = rs.getDouble("media");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return precio;
    }

    // Apartado n: select count(id) as total from productos
    // Apartado o: select max(precio) as maximo from productos
    // Apartado p: select min(precio) as minimo from productos

    public Map<String, Integer> obtenerCantidadCategorias() {
        Map<String, Integer> resultado = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select categoria, count(*) as total from productos group by categoria";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String categoria = rs.getString("categoria");
                int total = rs.getInt("total");
                resultado.put(categoria, total);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return resultado;
    }

    public List<String> obtenerCategoriasCaras(double precio) {
        List<String> cats = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select categoria from productos group by categoria having " +
                    "avg(precio) > ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setDouble(1, precio);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String categoria = rs.getString("categoria");
                cats.add(categoria);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return cats;
    }
}