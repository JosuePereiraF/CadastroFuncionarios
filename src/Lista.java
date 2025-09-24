import java.util.ArrayList;

public class Lista {
    private boolean ativo = false;
    private static Lista instancia = null;
    private ArrayList<Funcionario> funcionarios;

    private Lista() {
        funcionarios = new ArrayList<Funcionario>();
    }

    public static synchronized Lista getInstance(){
        if (instancia == null){
            instancia = new Lista();
        }
        return instancia;
    }

    public boolean adicionarFuncionario (int tipo, String nome, String cpf, double salario){
        CreatorFuncionario creator = CreatorFuncionario.getInstance();
        Funcionario f = creator.criarFuncionario(tipo, nome, cpf, salario);
        funcionarios.add(f);
        return true;
    }

    public boolean removerFuncionario (String cpf){
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionarios.remove(funcionario);
                return true;
            }
        }
        System.out.println("Funcionario não encontrado");
        return false;
    }

    public void listarFuncionarios(){
        for (Funcionario funcionario : funcionarios) {
            System.out.println("nome: "+funcionario.getNome()+" / cpf: "+funcionario.getCpf()+" / salario: "+funcionario.getSalario());
        }
    }

    public boolean acharFuncionario (String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                System.out.println("nome: " + funcionario.getNome() + " / cpf: " + funcionario.getCpf() + " / salario: " + funcionario.getSalario());
                return true;
            }
        }
        System.out.println("Funcionario nao encontrado");
        return false;
    }

    public boolean updateFuncionario(String nome, String cpf, double salario){
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.setNome(nome);
                funcionario.setSalario(salario);
            }
        }
        System.out.println("Funcionario nao encontrado");
        return false;
    }

}