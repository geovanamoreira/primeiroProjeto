import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        String nome = "Abigail";
        String tipoConta = "Corrente";
        int opcao = 0;
        double saldo = 1999.45;

        Scanner leitura = new Scanner(System.in);

        System.out.println("********************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println(("Tipo conta: " + tipoConta));
        System.out.println("Saldo atual: " + saldo);
        System.out.println("\n********************************");

        String menu = """
               \n*** Digite sua opção ***
               1 - Consultar saldo
               2 - Transferir valor
               3 - Receber valor
               4 - Sair
                """;

        while (opcao != 4){
            System.out.println(menu);
            opcao = leitura.nextInt();
            
            if (opcao == 1){
                System.out.println("Saldo: " + saldo);
            }
            
            else{
                if(opcao == 2){
                    System.out.println("Informe o valor a ser transferido: ");
                    double transferencia = leitura.nextDouble();

                    if (transferencia > saldo){
                        System.out.println("Saldo insuficiente");
                    }

                    else {
                        saldo = saldo - transferencia;
                        System.out.println("Transferência feita com sucesso! \nSaldo atual = " + saldo);
                    }
                }

                else{
                    if (opcao == 3) {
                        System.out.println("Informe o valor a ser recebido: ");
                        double receber = leitura.nextDouble();

                        saldo = saldo + receber;
                        System.out.println("Valor recebido com sucesso! \nSaldo atual = " + saldo);
                    }

                    else{
                        if(opcao != 4) {
                            System.out.println("Opção inválida.");
                        }
                    }
                }

            }
        }
    }
}
