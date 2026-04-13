package Exercicio3Alunos;

import filas.FilaInt;

import java.util.Scanner;

public class AtendimentoAlunos {


    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        FilaInt fila = new FilaInt();
        fila.init();

        int opcao;
        do{
            System.out.println("1 - Insere o aluno na fila");
            System.out.println("2 - Atende aluno");
            System.out.println("3 - Encerra atendimento");
            opcao = le.nextInt();

            switch (opcao){
                case 1:
                    System.out.print("Informe o RM do aluno: ");
                    int rm = le.nextInt();
                    fila.enqueue(rm);
                    break;
                case 2:
                    if (fila.isEmpty()) {
                        System.out.println("Não há alunos aguardando na fila");
                    }
                    else{
                        System.out.println("Aluno: " +fila.dequeue()+ " será atendido agora");
                    }
                    break;
                case 3:
                    if (!fila.isEmpty()){
                        System.out.print("Fila não está vazia!");
                        opcao = 0;
                    }
                    break;
                default:
                    System.out.println("Opção inválida");
            }

        } while (opcao!=3);
    }
}
