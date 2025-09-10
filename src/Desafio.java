import java.sql.SQLOutput;
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        String nomeCliente = " Cássia Fernanda Ferreira da Silva Messias";
        String tipoConta = "Conta Corrente";
        double saldo = 2000.80;
        int opcao = 0;

        System.out.println("+++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Nome do Cliente: " + nomeCliente);
        System.out.println("Tipo de Conta:" + tipoConta);
        System.out.println("Saldo Atual: " + saldo);
        System.out.println("+++++++++++++++++++++++++++++++++++++++++");

        String menu = """
                ++++++++++++++++++++++++++
                *** Digite uma opção ***
                 1- Consultar saldo
                 2- Transferir valor
                 3- Receber valor
                 4- Sair
                 +++++++++++++++++++++++++++
                \s""";
        Scanner leitura = new Scanner(System.in);
        while (opcao != 4) {
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1) {
                System.out.println("O saldo atualizado é: " + saldo);
            } else if (opcao == 2)
                System.out.println(" Qual o valor deseja transferir? ");
            double valor = leitura.nextDouble();
            if (valor > saldo) {
                System.out.println("Não a saldo para transferir");
            } else {
                saldo = -valor;
                System.out.println("Novo saldo" + saldo);
            }
        }
    }
}
