import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexao {
    // Dados do servidor MySQL: ajuste a senha para o seu computador
    private static final String URL = "jdbc:mysql://localhost:3306/empresa_a";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    // Abre e devolve uma nova conexão com o banco
    public static Connection getConexao() throws SQLException {
      return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
