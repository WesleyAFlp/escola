// =================================================================
// 3. PROFESSORDAO.java (Data Access Object)
// =================================================================
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 * Classe de Acesso a Dados (DAO) para a entidade Professor.
 * Implementa todas as operações CRUD (Create, Read, Update, Delete).
 */
public class ProfessorDAO {

    /**
     * VERIFICAÇÃO DE EMAIL
     */
    public boolean emailExiste(String email){
        String sql = "SELECT id FROM professores WHERE email = ? LIMIT 1";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); // Email encontrado
        } catch (Exception e){
            System.out.println("Erro ao verificar o E-mail: " + e.getMessage());
            return false;
        }
    }

    /**
     * CADASTRAR COM VERIFICAÇÃO
     */
    public boolean cadastrar(Professor professor) {
        if (emailExiste(professor.getEmail())) {
            System.out.println("Erro: E-mail já está está cadastrado!");
            return false;
        }
        return inserir(professor);
    }

    /**
     * CREATE: Insere um novo aluno no BD.
     */

    public boolean inserir(Professor professor){

        // Query SQL usa '?' (placeholders) para segurança (PreparedStatement).
        String sql = "INSERT INTO professores (nome, cpf, estado_civil, email, estado, cidade, especialidade) VALUES (?, ?, ?, ?, ?, ?, ?)";

        // try-with-resources: Garante o fechamento automático da Conexão e do PreparedStatement.
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getCpf());
            stmt.setString(3, professor.getEstadoCivil());
            stmt.setString(4, professor.getEmail());
            stmt.setString(5, professor.getEstado());
            stmt.setString(6, professor.getCidade());
            stmt.setString(7, professor.getEspecialidade());

            // Executa a instrução SQL de modificação (INSERT).
            stmt.executeUpdate();

            System.out.println("Professor cadastrado com sucesso!");
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
            return false;
        }
    }

    /**
     * READ ALL: Lista todos os professores do BD.
     * @return Lista de objetos Professor.
     */
    public List<Professor> listar() {
        List<Professor> lista = new ArrayList<>();
        String sql = "SELECT * FROM professores";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             // executeQuery() retorna o ResultSet (conjunto de resultados).
             ResultSet rs = stmt.executeQuery()) {

            // Itera sobre cada linha retornada pelo banco de dados.
            while (rs.next()) {
                // Mapeamento reverso: Converte a linha do BD em um objeto Aluno.
                Professor p = new Professor(
                        rs.getInt("id"), // Pega o valor da coluna 'id'
                        rs.getString("nome"), // Pega o valor da coluna 'nome'
                        rs.getString("cpf"), // Pega o valor da coluna 'cpf'
                        rs.getString("estado_civil"), // Pega o valor da coluna 'estadoCivil'
                        rs.getString("email"), // Pega o valor da coluna 'email'
                        rs.getString("estado"), // Pega o valor da coluna 'estado'
                        rs.getString("cidade"), // Pega o valor da coluna 'cidade'
                        rs.getString("especialidade") // Pega o valor da coluna 'especialidade' professorEspecialidade))
                );
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }


    /**
     * UPDATE: Atualiza os dados de um professor existente pelo ID.
     */
    public void atualizar(Professor professor) {
        // A cláusula WHERE id = ? é essencial para garantir a atualização do registro correto.
        String sql = "UPDATE professores SET nome = ?, cpf = ?, estado_civil = ?, email = ?, estado = ?, cidade = ?, especialidade = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // 1. Novos valores para Nome, Cpf, Estado Civil, Email, Estado, Cidade e Especialidade.
            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getCpf());
            stmt.setString(3, professor.getEstadoCivil());
            stmt.setString(4, professor.getEmail());
            stmt.setString(5, professor.getEstado());
            stmt.setString(6, professor.getCidade());
            stmt.setString(7, professor.getEspecialidade());

            // 2. ID do registro a ser atualizado (condição WHERE).
            stmt.setInt(8, professor.getId());

            stmt.executeUpdate();

            System.out.println("Professor atualizado!");

        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    /**
     * DELETE: Remove um registro do BD com base no ID.
     */
    public void deletar(int id) {
        String sql = "DELETE FROM professores WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Define o ID do professor a ser deletado.
            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Professor deletado!");

        } catch (Exception e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }

    /**
     * LOGIN
     */
    public Professor login(String email, String senha) {
        String sql = "SELECT * FROM professor WHERE email = ? AND senha = ? LIMIT 1";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Professor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getString("estado_civil"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getString("estado"),
                        rs.getString("cidade")
                );
            }
        }catch (Exception e) {
            System.out.println("Erro no login: " + e.getMessage());
        }

        return null;
    }

}
