import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        Funcionario[] funcionarios = new Funcionario[10];

        int quantidade;

        System.out.println("Quantos funcionarios deseja cadastrar?");
        quantidade = leia.nextInt();
        leia.nextLine();

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nFuncionario " + (i + 1));

            System.out.println("Digite o tipo:");
            System.out.println("1 - Assalariado");
            System.out.println("2 - Horista");

            int tipo = leia.nextInt();
            leia.nextLine();

            System.out.println("Nome:");
            String nome = leia.nextLine();

            System.out.println("CPF:");
            String cpf = leia.nextLine();

            System.out.println("Endereco:");
            String endereco = leia.nextLine();

            System.out.println("Telefone:");
            String telefone = leia.nextLine();

            System.out.println("Setor:");
            String setor = leia.nextLine();

            if (tipo == 1) {

                System.out.println("Salario mensal:");
                double salario = leia.nextDouble();
                leia.nextLine();

                funcionarios[i] = new Assalariado(
                        nome,
                        cpf,
                        endereco,
                        telefone,
                        setor,
                        salario
                );

            } else {

                System.out.println("Horas trabalhadas:");
                double horas = leia.nextDouble();

                System.out.println("Valor da hora:");
                double valorHora = leia.nextDouble();
                leia.nextLine();

                funcionarios[i] = new Horista(
                        nome,
                        cpf,
                        endereco,
                        telefone,
                        setor,
                        horas,
                        valorHora
                );
            }
        }

        System.out.println("\n--- FUNCIONARIOS CADASTRADOS ---");

        for (int i = 0; i < quantidade; i++) {

            funcionarios[i].mostrarDados();

            System.out.println("Pagamento: R$ "
                    + funcionarios[i].calcularPagamento());
        }

        System.out.println("\nDigite o percentual de aumento:");

        double aumento = leia.nextDouble();

        for (int i = 0; i < quantidade; i++) {

            funcionarios[i].aplicarAumento(aumento);
        }

        System.out.println("\n--- PAGAMENTOS ATUALIZADOS ---");

        for (int i = 0; i < quantidade; i++) {

            System.out.println(
                    funcionarios[i].getNome()
                    + " -> R$ "
                    + funcionarios[i].calcularPagamento()
            );
        }
    }
}