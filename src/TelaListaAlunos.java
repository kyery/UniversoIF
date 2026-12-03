import java.util.ArrayList;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TelaListaAlunos extends JFrame {
    private DefaultTableModel modelo;
    private JTable tabela;

    public TelaListaAlunos() {
        setTitle("Lista de Alunos");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        String[] colunas = {"ID", "Nome", "Matricula", "Modalidade", "Equipe", "Campus"};
        modelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modelo);
        tabela.setDefaultEditor(Object.class, null);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JButton buttonCadastrar = new JButton("Cadastrar");
        buttonCadastrar.addActionListener(e -> new TelaCadastro(this).setVisible(true));
        add(buttonCadastrar, BorderLayout.SOUTH);
    }

    public void carregarAlunos() {
        try {
            ArrayList<Aluno> listaAlunos = new AlunoDAO().listar();
            modelo.setRowCount(0);
            for (Aluno aluno : listaAlunos) {
                modelo.addRow(new Object[] {
                    aluno.getId(), aluno.getNome(), aluno.getMatricula(),
                    aluno.getModalidade(), aluno.getEquipe(), aluno.getCampus()
                });
            }
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao listar: " + e.getMessage());
        }
    }
}