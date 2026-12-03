import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        try {
            new AlunoDAO().criarTabela();
            TelaListaAlunos telaAlunos = new TelaListaAlunos();
            telaAlunos.carregarAlunos();
            telaAlunos.setVisible(true);
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao abrir o banco: " + e.getMessage());
        }
    }
}