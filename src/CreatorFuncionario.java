
public class CreatorFuncionario {
    private boolean ativo = false;
    private static CreatorFuncionario instancia = null;

    private CreatorFuncionario() {}

    public static synchronized CreatorFuncionario getInstance(){
        if (instancia == null){
            instancia = new CreatorFuncionario();
        }
        return instancia;
    }

    public Funcionario criarFuncionario(int tipo, String nome, String cpf, double salario) {
        if  (tipo == 1){
            return new Empregado(nome, cpf,  salario);
        } else if  (tipo == 2){
            return new Gerente(nome, cpf,  salario);
        }
        System.out.println("Tipo de funcionário não existente");
        return null;
    }

    public boolean isAtivo() {
        return this.ativo;
    }
    public void setAtivo(boolean b) {
        this.ativo = b;
    }


}