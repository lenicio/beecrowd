// https://resources.beecrowd.com/repository/UOJ_2061.html
// As Abas de Péricles

import java.util.Scanner;

public class Bee2061 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int qtdAbas = sc.nextInt();
        int qtdOperacoes = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < qtdOperacoes; i++) {
            String operacao = sc.nextLine();

            if (operacao.equals("fechou")) {
                qtdAbas++;
            }

            if (operacao.equals("clicou")) {
                qtdAbas--;
            }

        }
        System.out.println(qtdAbas);
    }
}
