package Exercicio4;

import filas.FilaInt;

import java.util.Scanner;

public class Processador {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        FilaInt fila = new FilaInt();
        fila.init();

        int opcao;
        int pid;

        do {
            System.out.println("1 - Submete processo");
            System.out.println("2 - Processa");
            System.out.println("3 - Shutdown");
            opcao = le.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Informe o PID do processo que está sendo submetido: ");
                    pid = le.nextInt();
                    fila.enqueue(pid);
                    break;
                case 2:
                    if (fila.isEmpty()) {
                        System.out.println("Não há processos na fila");
                    } else {
                        pid = fila.dequeue();
                        System.out.println("PID: " + pid + " será processado agora!");
                        System.out.println("...Execução...");
                        System.out.println("O processo concluiu? (1 - sim): ");
                        int resp = le.nextInt();
                        if (resp == 1) {
                            System.out.println("O processo " + pid + " foi concluído!");
                        } else {
                            System.out.println("O processo voltou para a fila!");
                            fila.enqueue(pid);
                        }
                    }
                    break;
                case 3:
                    if (!fila.isEmpty()) {
                        System.out.println("Ainda há processos em execução!");
                        System.out.println("Deseja fechar todos os processos? (1-sim) ");
                        int resp = le.nextInt();
                        if (resp == 1) {
                            System.out.println("Fechando os processos!");
                            while (!fila.isEmpty()) {
                                System.out.println("Processo " + fila.dequeue() + " foi encerrado!");
                            }
                        } else {
                            opcao = 0;
                        }
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 3);
    }
}
