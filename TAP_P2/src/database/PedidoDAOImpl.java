package database;
import Algoritmos.Pedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAOImpl implements PedidoDAO {
    private final Connection conn;

    public PedidoDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public boolean insertar(Pedido pedido) {
        String sql = "INSERT INTO pedidos (cliente, producto, cantidad, precio) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, pedido.getCliente());
            stmt.setString(2, pedido.getProducto());
            stmt.setInt(3, pedido.getCantidad());
            stmt.setDouble(4, pedido.getPrecio());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        pedido.setId(rs.getLong(1));
                    }
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar pedido: " + e.getMessage());
        }

        return false;
    }

    @Override
    public Pedido obtenerPorId(Long id) {
        String sql = "SELECT * FROM pedidos WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Pedido(
                            rs.getLong("id"),
                            rs.getString("cliente"),
                            rs.getString("producto"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener pedido por ID: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Pedido> listar() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedidos";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Pedido(
                        rs.getLong("id"),
                        rs.getString("cliente"),
                        rs.getString("producto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar pedidos: " + e.getMessage());
        }

        return lista;
    }

    @Override
    public boolean actualizar(Pedido pedido) {
        String sql = "UPDATE pedidos SET cliente = ?, producto = ?, cantidad = ?, precio = ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pedido.getCliente());
            stmt.setString(2, pedido.getProducto());
            stmt.setInt(3, pedido.getCantidad());
            stmt.setDouble(4, pedido.getPrecio());
            stmt.setLong(5, pedido.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar pedido: " + e.getMessage());
        }

        return false;
    }

    @Override
    public boolean eliminar(Long id) {
        String sql = "DELETE FROM pedidos WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar pedido: " + e.getMessage());
        }

        return false;
    }
}