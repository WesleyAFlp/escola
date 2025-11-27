// =================================================================
// 2. PROFESSOR.java (Entidade/Model)
// =================================================================

import java.time.LocalDateTime;

/**
 * Entidade Professor (Model).
 * Armazena os dados do professor e segue o princípio do Encapsulamento.
 */
public class Professor {
    // Atributos privados
    private int id; // Chave primária
    private String nome;
    private String cpf;
    private String estadoCivil;
    private String email;
    private String estado;
    private String cidade;
    private String especialidade;

    /**
     * Construtor para INSERÇÃO (CREATE), onde o ID ainda não existe.
     */
    public Professor(String nome, String cpf, String estadoCivil, String email,String estado, String cidade, String especialidade){
        this.nome = nome;
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.email = email;
        this.estado = estado;
        this.cidade = cidade;
        this.especialidade = especialidade;
    }

    /**
     * Construtor para LEITURA (READ) ou ATUALIZAÇÃO (UPDATE), onde o ID já é conhecido.
     */
    public Professor(int id, String nome, String cpf, String estadoCivil, String email,String estado, String cidade, String especialidade){
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.estadoCivil = estadoCivil;
        this.email = email;
        this.estado = estado;
        this.cidade = cidade;
        this.especialidade = especialidade;
    }

    // Métodos Getters (Acessores)
    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    }
    public String getEstadoCivil() {
        return estadoCivil;
    }
    public String getEmail() {
        return email;
    }
    public String getEstado() {
        return estado;
    }
    public String getCidade() {
        return cidade;
    }
    public String getEspecialidade() {
        return especialidade;
    }

    // Métodos Setters (Modificadores)
    public void setId(int id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}
