package dao;

import modelo.Pelicula;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PeliculaDAO {
    private String url = "jdbc:sqlite:ud6.sqlite3";

    public List<Pelicula> obtenerPeliculas() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerDrama() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas where genero = 'Drama'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerDuracionMayor() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas where duracion > 150";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerPuntuacionMayor() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas where puntuacion > 8.5";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerEmpiezaT() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas where titulo like 'T%'";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerOrdenadasPuntuacion() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas order by puntuacion desc";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtenerOrdenadasDuracion() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas order by duracion asc";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public List<Pelicula> obtener3MejoresPuntuacion() {
        List<Pelicula> peliculas = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select * from peliculas order by puntuacion desc limit 3";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                int duracion = rs.getInt("duracion");
                double puntuacion = rs.getDouble("puntuacion");
                Pelicula p = new Pelicula(titulo, genero, duracion, puntuacion);
                peliculas.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return peliculas;
    }

    public double obtenerDuracionMedia() {
        double media = 0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select avg(duracion) as media from peliculas";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                media = rs.getDouble("media");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return media;
    }

    public double obtenerTotal() {
        int total = 0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select count(id) as total from peliculas";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                total = rs.getInt("total");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return total;
    }

    public double obtenerPuntuacionMaxima() {
        double maximo = 0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select max(puntuacion) as maximo from peliculas";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                maximo = rs.getDouble("maximo");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return maximo;
    }

    public double obtenerPuntuacionMinima() {
        double minimo = 0;
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select min(puntuacion) as minimo from peliculas";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                minimo = rs.getDouble("minimo");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return minimo;
    }

    public Map<String, Integer> obtenerTotalPorGenero() {
        Map<String, Integer> res = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select genero, count(id) as total from peliculas group by genero";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String genero = rs.getString("genero");
                int total = rs.getInt("total");
                res.put(genero, total);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return res;
    }

    public Map<String, Double> obtenerGenerosPuntuacionMayor() {
        Map<String, Double> res = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url)) {
            String sql = "select genero, avg(puntuacion) as media from peliculas " +
                    "group by genero having avg(puntuacion) > 8";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String genero = rs.getString("genero");
                double media = rs.getDouble("media");
                res.put(genero, media);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return res;
    }
}
