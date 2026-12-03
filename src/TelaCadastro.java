import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class TelaCadastro extends JFrame {
    JTextField textFieldNome;
    JTextField textFieldMatricula;
    JTextField textFieldModalidade;
    JTextField textFieldEquipe;
    JTextField textFieldCampus;
    
    private TelaListaAlunos telaLista;

    public TelaCadastro(TelaListaAlunos telaLista) {
        this.telaLista = telaLista;
        setTitle("Cadastro de Alunos");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(30, 30, 100, 30);
        add(labelNome);

        textFieldNome = new JTextField();
        textFieldNome.setBounds(130, 30, 200, 30);
        add(textFieldNome);

        JLabel labelMatricula = new JLabel("Matricula:");
        labelMatricula.setBounds(30, 70, 100, 30);
        add(labelMatricula);

        textFieldMatricula = new JTextField();
        textFieldMatricula.setBounds(130, 70, 200, 30);
        add(textFieldMatricula);

        JLabel labelModalidade = new JLabel("Modalidade:");
        labelModalidade.setBounds(30, 110, 100, 30);
        add(labelModalidade);

        textFieldModalidade = new JTextField();
        textFieldModalidade.setBounds(130, 110, 200, 30);
        add(textFieldModalidade);

        JLabel labelEquipe = new JLabel("Equipe:");
        labelEquipe.setBounds(30, 150, 100, 30);
        add(labelEquipe);

        textFieldEquipe = new JTextField();
        textFieldEquipe.setBounds(130, 150, 200, 30);
        add(textFieldEquipe);

        JLabel labelCampus = new JLabel("Campus:");
        labelCampus.setBounds(30, 190, 100, 30);
        add(labelCampus);

        textFieldCampus = new JTextField();
        textFieldCampus.setBounds(130, 190, 200, 30);
        add(textFieldCampus);

        JButton buttonSalvar = new JButton("Salvar");
        buttonSalvar.setBounds(130, 235, 100, 30);
        buttonSalvar.addActionListener(e -> salvar());
        add(buttonSalvar);
    }

    public void salvar() {
        String nome = textFieldNome.getText();
        String txtMatricula = textFieldMatricula.getText();
        String txtModalidade = textFieldModalidade.getText();
        String txtEquipe = textFieldEquipe.getText();
        String txtCampus = textFieldCampus.getText();

        if (nome.isBlank() || txtMatricula.isBlank() || txtModalidade.isBlank() || txtEquipe.isBlank() || txtCampus.isBlank()) {
            JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos.");
            return;
        }

        try {
            int matricula = Integer.parseInt(txtMatricula);

            Aluno aluno = new Aluno();
            aluno.setNome(nome);
            aluno.setMatricula(matricula);
            aluno.setModalidade(txtModalidade);
            aluno.setEquipe(txtEquipe);
            aluno.setCampus(txtCampus);

            AlunoDAO alunoDAO = new AlunoDAO();
            alunoDAO.inserir(aluno);

            JOptionPane.showMessageDialog(this, "Aluno salvo com sucesso!");

            telaLista.carregarAlunos();
            dispose();
        } catch (java.sql.SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Matricula deve ser um número válido.");
        }
    }
}