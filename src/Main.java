import dao.ProductoDAO;
import modelo.Producto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();
        System.out.println(productoDAO.obtenerCategoriasCaras(9999));
    }
}