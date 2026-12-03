public class Aluno {
    private String nome;
    private int id;
    private int matricula;
    private String modalidade;
    private String campus;
    private String equipe;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    public void setEquipe(String equipe) {
        this.equipe = equipe;
    }

    public String getNome() {
        return nome;
    }

    public int getMatricula() {
        return matricula;
    }

    public String getModalidade() {
        return modalidade;
    }

    public String getCampus() {
        return campus;
    }

    public String getEquipe() {
        return equipe;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}