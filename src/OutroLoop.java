import java.util.Scanner;

public class OutroLoop {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double avaliacao = 0;
        int totalNotas = 0;

        //!= é diferente
        while (avaliacao != -1) {
            System.out.println("Diga sua avaliação para o filme ou -1 para encerrar:");
            avaliacao = leitura.nextDouble();

            if (avaliacao != -1){
                mediaAvaliacao += avaliacao;
                totalNotas++;
            }
        }

        System.out.println("Média de avaliações: " + mediaAvaliacao/totalNotas);
    }
}
