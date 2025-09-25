package calculadora;

import java.util.ArrayList;
import java.util.Scanner;

public class calculadora_java {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> historico = new ArrayList<>();

        double numero1, numero2, resultado;
        int opcao;

        do {
            System.out.println("====== CALCULADORA ======");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Potência (x^y)");
            System.out.println("6 - Raiz Quadrada");
            System.out.println("7 - Porcentagem (x% de y)");
            System.out.println("8 - Ver Histórico");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            if (opcao == 0) {
                System.out.println("Encerrando calculadora...");
                break;
            }

            switch (opcao) {
                case 1: // soma
                    System.out.print("Digite o primeiro número: ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    numero2 = scanner.nextDouble();
                    resultado = numero1 + numero2;
                    System.out.println("Resultado: " + resultado);
                    historico.add(numero1 + " + " + numero2 + " = " + resultado);
                    break;

                case 2: // subtração
                    System.out.print("Digite o primeiro número: ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    numero2 = scanner.nextDouble();
                    resultado = numero1 - numero2;
                    System.out.println("Resultado: " + resultado);
                    historico.add(numero1 + " - " + numero2 + " = " + resultado);
                    break;

                case 3: // multiplicação
                    System.out.print("Digite o primeiro número: ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    numero2 = scanner.nextDouble();
                    resultado = numero1 * numero2;
                    System.out.println("Resultado: " + resultado);
                    historico.add(numero1 + " * " + numero2 + " = " + resultado);
                    break;

                case 4: // divisão
                    System.out.print("Digite o primeiro número: ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    numero2 = scanner.nextDouble();
                    if (numero2 != 0) {
                        resultado = numero1 / numero2;
                        System.out.println("Resultado: " + resultado);
                        historico.add(numero1 + " / " + numero2 + " = " + resultado);
                    } else {
                        System.out.println("Erro: divisão por zero!");
                    }
                    break;

                case 5: // potência
                    System.out.print("Digite a base: ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o expoente: ");
                    numero2 = scanner.nextDouble();
                    resultado = Math.pow(numero1, numero2);
                    System.out.println("Resultado: " + resultado);
                    historico.add(numero1 + "^" + numero2 + " = " + resultado);
                    break;

                case 6: // raiz quadrada
                    System.out.print("Digite um número: ");
                    numero1 = scanner.nextDouble();
                    if (numero1 >= 0) {
                        resultado = Math.sqrt(numero1);
                        System.out.println("Resultado: " + resultado);
                        historico.add("√" + numero1 + " = " + resultado);
                    } else {
                        System.out.println("Erro: número negativo não possui raiz real!");
                    }
                    break;

                case 7: // porcentagem
                    System.out.print("Digite o valor (x): ");
                    numero1 = scanner.nextDouble();
                    System.out.print("Digite o total (y): ");
                    numero2 = scanner.nextDouble();
                    resultado = (numero1 / 100) * numero2;
                    System.out.println(numero1 + "% de " + numero2 + " = " + resultado);
                    historico.add(numero1 + "% de " + numero2 + " = " + resultado);
                    break;

                case 8: // histórico
                    if (historico.isEmpty()) {
                        System.out.println("Nenhuma operação realizada ainda.");
                    } else {
                        System.out.println("=== Histórico de Operações ===");
                        for (String h : historico) {
                            System.out.println(h);
                        }
                    }
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

            System.out.println(); // linha em branco para separar

        } while (opcao != 0);

        scanner.close();
    }
}
