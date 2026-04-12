import dao.PeliculaDAO;
import dao.ProductoDAO;
import modelo.Producto;

public class Main {
    public static void main(String[] args) {
        PeliculaDAO peliculaDAO = new PeliculaDAO();
        System.out.println(peliculaDAO.obtenerPeliculas());
        System.out.println(peliculaDAO.obtenerDrama());
        System.out.println(peliculaDAO.obtenerDuracionMayor());
        System.out.println(peliculaDAO.obtenerPuntuacionMayor());
        System.out.println(peliculaDAO.obtenerEmpiezaT());
        System.out.println(peliculaDAO.obtenerOrdenadasPuntuacion());
        System.out.println(peliculaDAO.obtenerOrdenadasDuracion());
        System.out.println(peliculaDAO.obtener3MejoresPuntuacion());
        System.out.println(peliculaDAO.obtenerDuracionMedia());
        System.out.println(peliculaDAO.obtenerTotal());
        System.out.println(peliculaDAO.obtenerPuntuacionMaxima());
        System.out.println(peliculaDAO.obtenerPuntuacionMinima());
        System.out.println(peliculaDAO.obtenerTotalPorGenero());
        System.out.println(peliculaDAO.obtenerGenerosPuntuacionMayor());
    }
}