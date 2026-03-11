package database;

import Algoritmos.Pedido;
import java.util.List;

public interface PedidoDAO {
    boolean insertar(Pedido pedido);
    Pedido obtenerPorId(Long id);
    List<Pedido> listar();
    boolean actualizar(Pedido pedido);
    boolean eliminar(Long id);
}
