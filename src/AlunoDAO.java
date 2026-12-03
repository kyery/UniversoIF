import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AlunoDAO {
    private Connection conectar() throws SQLException {
        return DriverManager.getConnection("jdbc:sqlite:sistema.db");
    }

    public void criarTabela() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS aluno ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT NOT NULL, "
                + "matricula NOT NULL, modalidade TEXT NOT NULL, equipe TEXT NOT NULL, campus TEXT NOT NULL)";
        try (Connection conexao = conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.executeUpdate();
        }
    }

    public ArrayList<Aluno> listar() throws SQLException {
        ArrayList<Aluno> alunos = new ArrayList<Aluno>();
        String sql = "SELECT * FROM aluno ORDER BY id";
        try (Connection conexao = conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {
            while (resultado.next()) {
                Aluno p = new Aluno();
                p.setId(resultado.getInt("id"));
                p.setNome(resultado.getString("nome"));
                p.setMatricula(resultado.getInt("matricula"));
                p.setModalidade(resultado.getString("modalidade"));
                p.setEquipe(resultado.getString("equipe"));
                p.setCampus(resultado.getString("campus"));
                alunos.add(p);
            }
        }
        return alunos;
    }

    public void inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (nome, matricula, modalidade, equipe, campus) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getMatricula());
            stmt.setString(3, aluno.getModalidade());
            stmt.setString(4, aluno.getEquipe());
            stmt.setString(5, aluno.getCampus());
            stmt.executeUpdate();
        }
    }
}