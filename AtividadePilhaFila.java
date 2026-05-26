package atividade_pilha_fila;

import java.util.LinkedList;
import java.util.Scanner;
import java.util.Stack;

public class AtividadePilhaFila {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Stack<Integer> pilha = new Stack<Integer>();
        LinkedList<Integer> fila = new LinkedList<Integer>();

        for (int i = 1; i <= 15; i++) {
            System.out.println("Digite o " + i + " numero:");
            int numero = entrada.nextInt();

            if (numero % 2 == 0) {
                pilha.push(numero);
            } else {
                fila.add(numero);
            }
        }

        System.out.println("Dados da pilha:");

        if (pilha.empty()) {
            System.out.println("A pilha esta vazia.");
        } else {
            System.out.println("Topo da pilha: " + pilha.peek());
        }

        System.out.println("Quantidade de pares na pilha: " + pilha.size());
        System.out.println("Numeros da pilha: " + pilha);

        System.out.println("Dados da fila:");

        if (fila.isEmpty()) {
            System.out.println("A fila esta vazia.");
        } else {
            System.out.println("Inicio da fila: " + fila.peekFirst());
            System.out.println("Fim da fila: " + fila.peekLast());
        }

        System.out.println("Quantidade de elementos na fila: " + fila.size());
        System.out.println("Elementos da fila: " + fila);

        entrada.close();
    }
}
