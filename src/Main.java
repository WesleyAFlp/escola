// =================================================================
// 4. MAIN.java (Interface de Usuário/Teste)
// =================================================================
import java.util.Scanner;

/**
 * Classe Principal de Execução.
 * Simula a interface do usuário e testa as operações CRUD chamando o AlunoDAO.
 */
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
                                    // Aluno
        // Instancia o objeto DAO para ter acesso aos métodos de persistência.
        AlunoDAO alunoDao = new AlunoDAO();

        System.out.println("=== CADASTRO DE ALUNO ===");

        // --- 1. Operação CREATE (Criação) ---
        System.out.print("Digite o nome do aluno: ");
        String alunoNome = sc.nextLine();

        System.out.print("Digite o email do aluno: ");
        String alunoEmail = sc.nextLine();

        // Cria o objeto POO (sem ID, que será gerado pelo BD).
        Aluno novoAluno = new Aluno(alunoNome, alunoEmail);
        // Chama o método DAO para persistir o objeto.
        alunoDao.inserir(novoAluno);

        // --- 2. Operação READ (Leitura/Listagem) ---
        System.out.println("\n--- LISTA DE ALUNOS ---");
        // Chama o método DAO que retorna a lista de objetos Aluno do BD.
        for (Aluno al : alunoDao.listar()) {
            System.out.println(al.getId() + " - " + al.getNome() + " - " + al.getEmail());
        }

        // --- 3. Operação UPDATE (Atualização) ---
        System.out.println("\n=== ATUALIZAR UM ALUNO ===");
        System.out.print("Digite o ID do aluno que deseja atualizar: ");
        int idAlunoAtualizar = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.

        System.out.print("Novo nome: ");
        String novoAlunoNome = sc.nextLine();

        System.out.print("Novo email: ");
        String novoAlunoEmail = sc.nextLine();

        // Cria o objeto Aluno completo (com ID) para enviar a atualização.
        Aluno alunoAtualizado = new Aluno(idAlunoAtualizar, novoAlunoNome, novoAlunoEmail);
        alunoDao.atualizar(alunoAtualizado);

        // --- 4. Operação DELETE (Exclusão) ---
        System.out.println("\n=== DELETAR UM ALUNO ===");
        System.out.print("Digite o ID do aluno que deseja deletar: ");
        int idAlunoDelete = sc.nextInt();

        // Chama o método DAO para deletar o registro pelo ID.
        alunoDao.deletar(idAlunoDelete);

                                      // Professor
        // Instancia o objeto DAO para ter acesso aos métodos de persistência.
        ProfessorDAO professorDao = new ProfessorDAO();

        System.out.println("=== CADASTRO DE PROFESSOR ===");

        // --- 1. Operação CREATE (Criação) ---
        System.out.print("Digite seu nome: ");
        String professorNome = sc.nextLine();

        System.out.print("Digite seu cpf: ");
        String professorCpf = sc.nextLine();

        System.out.print("Digite seu estado civil: ");
        String professorEstadoCivil = sc.nextLine();

        System.out.print("Digite seu email: ");
        String professorEmail = sc.nextLine();

        System.out.println("Digite a sua senha: ");
        String professorSenha = sc.nextLine();

        System.out.print("Digite o estado onde vive: ");
        String professorEstado = sc.nextLine();

        System.out.print("Digite a cidade onde mora: ");
        String professorCidade = sc.nextLine();

        System.out.print("Digite sua especialidade: ");
        String professorEspecialidade = sc.nextLine();

        // Cria o objeto POO (sem ID, que será gerado pelo BD).
        Professor novoProfessor = new Professor(professorNome, professorCpf, professorEstadoCivil, professorEmail, professorSenha, professorSenha, professorEstado, professorCidade, professorEspecialidade);
        // Chama o método DAO para persistir o objeto.
        professorDao.cadastrar(novoProfessor);

        // LOGIN
        System.out.println("=== LOGIN ===");
        System.out.println("Digite o E-mail: ");
        String email = sc.nextLine();
        System.out.println("Digite a senha: ");
        String senha = sc.nextLine();
        professorDao.login(email, senha);

        // --- 2. Operação READ (Leitura/Listagem) ---
        System.out.println("\n--- LISTA DE PROFESSORES ---");
        // Chama o método DAO que retorna a lista de objetos Professor do BD.
        for (Professor pr : professorDao.listar()) {
            System.out.println(pr.getId() + " - " + pr.getNome() + " - " + pr.getEmail());
        }

        // --- 3. Operação UPDATE (Atualização) ---
        System.out.println("\n=== ATUALIZAR UM PROFESSOR ===");
        System.out.print("Digite o ID do professor que deseja atualizar: ");
        int idProfessorAtualizar = sc.nextInt();
        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.

        System.out.print("Novo nome: ");
        String novoProfessorNome = sc.nextLine();

        System.out.print("Novo cpf: ");
        String novoProfessorCpf = sc.nextLine();

        System.out.print("Novo estado civil: ");
        String novoProfessorEstadoCivil = sc.nextLine();

        System.out.print("Novo email: ");
        String novoProfessorEmail = sc.nextLine();

        System.out.print("Novo estado: ");
        String novoProfessorEstado = sc.nextLine();

        System.out.print("Nova cidade: ");
        String novoProfessorCidade = sc.nextLine();

        System.out.print("Nova especialidade: ");
        String novoProfessorEspecialidade = sc.nextLine();

        // Cria o objeto Aluno completo (com ID) para enviar a atualização.
        Professor professorAtualizado = new Professor(idProfessorAtualizar, novoProfessorNome, novoProfessorCpf, novoProfessorEstadoCivil, novoProfessorEmail, novoProfessorEstado, novoProfessorCidade, novoProfessorEspecialidade);
        professorDao.atualizar(professorAtualizado);

        // --- 4. Operação DELETE (Exclusão) ---
        System.out.println("\n=== DELETAR UM PROFESSOR ===");
        System.out.print("Digite o ID do aluno que deseja deletar: ");
        int idProfessorDelete = sc.nextInt();

        // Chama o método DAO para deletar o registro pelo ID.
        professorDao.deletar(idProfessorDelete);

        sc.close();
    }
}