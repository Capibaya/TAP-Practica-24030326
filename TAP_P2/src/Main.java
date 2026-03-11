import Algoritmos.Pedido;
import database.DataBaseConnection;
import database.PedidoDAO;
import database.PedidoDAOImpl;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            //Obtener conexión a la base de datos
            Connection conn = DataBaseConnection.getConnection();

            //Crear instancia DAO
            PedidoDAO pedidoDAO = new PedidoDAOImpl(conn);

            // Crear nuevo pedido
            Pedido nuevoPedido = new Pedido(null, "Victor", "Café Latte", 2, 85.50);

            //Guardar pedido en la BD
            if (pedidoDAO.insertar(nuevoPedido)) {
                System.out.println("Pedido insertado correctamente:");
                System.out.println(nuevoPedido);
            }

            // Listar los pedidos
            System.out.println("\nLista de pedidos:");
            List<Pedido> pedidos = pedidoDAO.listar();

            for (Pedido p : pedidos) {
                System.out.println(p);
            }

            // Buscar pedido por ID
            System.out.println("\nBuscar pedido con ID 1:");
            Pedido pedido = pedidoDAO.obtenerPorId(1L);

            if (pedido != null) {
                System.out.println(pedido);
            }

            // Actualizar pedido
            if (pedido != null) {
                pedido.setProducto("Capuccino");
                pedido.setCantidad(3);

                if (pedidoDAO.actualizar(pedido)) {
                    System.out.println("\nPedido actualizado:");
                    System.out.println(pedidoDAO.obtenerPorId(pedido.getId()));
                }
            }

            /* Eliminar pedido
            Long idEliminar = 2L;

            if (pedidoDAO.eliminar(idEliminar)) {
                System.out.println("\nPedido eliminado con ID: " + idEliminar);
            }*/

            // Cerrar conexion
            DataBaseConnection.closeConnection();

        } catch (SQLException e) {
            System.err.println("Error de base de datos: " + e.getMessage());
        }
    }
}