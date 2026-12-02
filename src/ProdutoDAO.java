import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {

    // C - Create: cadastra um produto novo
    public void inserir(Produto p) throws SQLException {
        String sql = "INSERT INTO produto (codigo, descricao, preco, estoque) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getDescricao());
            ps.setDouble(3, p.getPreco());
            ps.setInt(4, p.getEstoque());

            ps.executeUpdate();
        }
    }

    // R - Read: devolve todos os produtos, em ordem de código
    public List<Produto> listar() throws SQLException {
        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto ORDER BY codigo";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(montarProduto(rs));
            }
        }

        return lista;
    }

    // U - Update: altera descrição, preço e estoque do produto com este id
    public int atualizar(Produto p) throws SQLException {
        String sql = "UPDATE produto SET descricao = ?, preco = ?, estoque = ? "
                   + "WHERE id = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getDescricao());
            ps.setDouble(2, p.getPreco());
            ps.setInt(3, p.getEstoque());
            ps.setInt(4, p.getId());

            return ps.executeUpdate();
        }
    }

    // D - Delete: exclui o produto com este id
    public int excluir(int id) throws SQLException {
        String sql = "DELETE FROM produto WHERE id = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate();
        }
    }

    // Desafio 1: busca um produto pelo código (null se não existir)
    public Produto buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE codigo = ?";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return montarProduto(rs);
                }
            }
        }

        return null;
    }

    // Desafio 2: produtos com estoque menor que o limite, do menor para o maior
    public List<Produto> listarEstoqueBaixo(int limite) throws SQLException {
        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE estoque < ? ORDER BY estoque";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limite);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarProduto(rs));
                }
            }
        }

        return lista;
    }

    // Desafio 3: soma de preço x estoque de todos os produtos
    public double valorTotalEstoque() throws SQLException {
        String sql = "SELECT SUM(preco * estoque) FROM produto";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1); // SUM sem linhas devolve NULL -> 0.0
            }
        }

        return 0.0;
    }

    // Desafio 4: busca produtos cuja descrição contém o trecho
    public List<Produto> buscarPorDescricao(String trecho) throws SQLException {
        List<Produto> lista = new ArrayList<>();

        String sql = "SELECT id, codigo, descricao, preco, estoque "
                   + "FROM produto WHERE descricao LIKE ? ORDER BY codigo";

        try (Connection con = conexao.getConexao();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + trecho + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(montarProduto(rs));
                }
            }
        }

        return lista;
    }

    // Auxiliar: converte a linha atual do ResultSet em Produto
    private Produto montarProduto(ResultSet rs) throws SQLException {
        return new Produto(
            rs.getInt("id"),
            rs.getString("codigo"),
            rs.getString("descricao"),
            rs.getDouble("preco"),
            rs.getInt("estoque")
        );
    }
}
