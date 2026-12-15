/*
 
 * Integrantes: Lucas dos Santos Manoel Sperandio Locateli (RA: 10734907) | Fernanda Maffei Fabretti (RA: 10409067)
 */

public class Ingresso {
    private int codigo;
    private String nome;
    private String setor;
    private String dia;
    private boolean entrou;

    public Ingresso(int codigo, String nome, String setor, String dia) {
        this.codigo = codigo;
        this.nome = nome;
        this.setor = setor;
        this.dia = dia;
        this.entrou = false;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getSetor() { return setor; }
    public String getDia() { return dia; }
    public boolean isEntrou() { return entrou; }
    public void setEntrou(boolean entrou) { this.entrou = entrou; }
}
