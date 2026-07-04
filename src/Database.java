import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    public Database() {}

    public Connection Connect(Boolean Update) throws Exception {
        try {
            Connection conn = DriverManager.getConnection("jdbc:h2:./banco", "sa", "");

            if (Update) {
                RefreshBase(conn);
            }

            return conn;
        } catch (SQLException e) {
            throw new Exception("Erro ao conectar ao banco de dados: " + e.getMessage(), e);
        }
    }

    private void RefreshBase(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS pessoa (id INT PRIMARY KEY, nome VARCHAR(255), data_nasc DATE)";
            stmt.execute(sql);

            // MERGE evita erro de chave primaria duplicada quando o metodo roda mais de uma vez
            sql = "MERGE INTO pessoa (id, nome, data_nasc) KEY(id) VALUES"
                + "(3, 'Bruno', '1980-01-01'), (4, 'Flavia', '1990-01-01')";
            stmt.execute(sql);
        }
    }
}
