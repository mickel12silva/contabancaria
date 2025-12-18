import java.util.Scanner;

public class ContaSimples {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        double saldo = 1000.00;

        System.out.println("---- Banco AvançaTech - Java ----");
        System.out.println("Seu saldo atual é R$ " + saldo);

        System.out.println(" Escolha uma opção");
        System.out.println("1 - Depósito");
        System.out.println("2 - Sacar");
        System.out.println("3 - Consultar saldo apenas");
        System.out.println("Digite o número de uma das opções acima");

        int opcao = leitor.nextInt();

        //Usando o laço switch()/case

        switch (opcao) {
            case 1:
                System.out.println("Digite o valor do depósito: ");
                double deposito = leitor.nextDouble();
                saldo = saldo + deposito;
                System.out.println("Seu novo saldo: R$ " + saldo);
                break; //encerra a execução desse caso
            case 2:
                System.out.println("Digite o valor do saque");
                double saque = leitor.nextDouble();

                //Verificando se ha saldo suficiente usando o operador logico IF
                if (saque <= saldo) {
                    saldo = saldo - saque;
                    System.out.println("Saque realizado! Saldo atual : R$ " + saldo);
                } else {
                    System.out.println("Saldo Insuficiente para esta operação");
                }
                break;

            case 3:
                System.out.println("Seu saldo atual é de: R$ " + saldo);
                break;
            default:
                System.out.println("Opção Invalida.");
                break;
        }
        System.out.println("Sessão finalizada. Obrigada ");
    }

}
