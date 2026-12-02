import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class texteConecao {
    public static void main(String[] args) {
        String url =  "jdbc:mysql://localhost:3306/empresa_a";
        String usuario = "root";
        String senha = "root";

        try (Connection conexao = DriverManager.getConnection(url, usuario, senha)) {
            System.out.println("Conectado ao banco empresa_a!");
        } catch (SQLException e) {
            System.out.println("Falha na conexao: " + e.getMessage());
        }
    }
}