import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Lista lista = Lista.getInstance();
        int end = 0;
        Scanner sc = new Scanner(System.in);
        while (end == 0) {
            System.out.println("O que deseja fazer?");
            System.out.println("1- Criar funcionario");
            System.out.println("2- Remover funcionario");
            System.out.println("3- Listar funcionarios");
            System.out.println("4- Buscar funcionario");
            System.out.println("5- modificar funcionario");
            System.out.println("6- Sair");

            int opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Digite o tipo do funcionario: ");
                System.out.println("1 - empregado");
                System.out.println("2 - Gerente");
                int tipo = sc.nextInt();
                System.out.println("Digite o nome do funcionario: ");
                String nome = sc.next();
                System.out.println("Digite o salario do funcionario: ");
                double salario = sc.nextDouble();
                System.out.println("Digite o cpf do funcionario: ");
                String cpfAdd = sc.next();

                lista.adicionarFuncionario(tipo, nome, cpfAdd, salario);
            } else if (opcao == 2) {
                System.out.println("Digite o cpf do funcionario: ");
                String cpfRemove = sc.next();
                lista.removerFuncionario(cpfRemove);
            } else  if (opcao == 3) {
                lista.listarFuncionarios();
            } else  if (opcao == 4) {
                System.out.println("Digite o cpf do funcionario: ");
                String cpfBuscar = sc.next();

                lista.acharFuncionario(cpfBuscar);
            } else  if (opcao == 5) {
                System.out.println("Digite o cpf do funcionario: ");
                String cpfModificar = sc.next();
                System.out.println("Digite o nome do funcionario: ");
                String nomeMod = sc.next();
                System.out.println("Digite o salario do funcionario: ");
                double salarioMod = sc.nextDouble();

                lista.updateFuncionario(nomeMod, cpfModificar, salarioMod);
            } else  if (opcao == 6) {
                    end = 1;
            }
        }
    }
}