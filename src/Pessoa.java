import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pessoa {
    private int id;
    private String nome;
    private Date dataNascimento;

    public Pessoa() {}

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getDataNascimento() {
        return this.dataNascimento != null ? this.dataNascimento.toString() : null;
    }

    public List<Pessoa> Selecionar() throws Exception {
        String sql = "SELECT id, nome, data_nasc FROM pessoa";

        try (Connection conn = new Database().Connect(true);
             Statement stmt = conn.createStatement();
             ResultSet reg = stmt.executeQuery(sql)) {

            return Mapper(reg);
        } catch (SQLException e) {
            throw new Exception("Erro ao consultar pessoas: " + e.getMessage(), e);
        }
    }

    private List<Pessoa> Mapper(ResultSet reg) throws SQLException {
        List<Pessoa> lst = new ArrayList<Pessoa>();

        while (reg.next()) {
            Pessoa p = new Pessoa();
            p.id = reg.getInt("id");
            p.nome = reg.getString("nome");
            p.dataNascimento = reg.getDate("data_nasc");

            lst.add(p);
        }
        return lst;
    }
}
