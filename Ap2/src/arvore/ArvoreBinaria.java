package arvore;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ArvoreBinaria {
    No raiz;

    void inserir(int valor) {
        raiz = inserirRec(raiz, valor);
    }

    No inserirRec(No raiz, int valor) {
        if (raiz == null) {
            raiz = new No(valor);
            return raiz;
        }

        if (valor < raiz.valor)
            raiz.esquerda = inserirRec(raiz.esquerda, valor);
        else
            raiz.direita = inserirRec(raiz.direita, valor);

        return raiz;
    }

    void emOrdem(No raiz) {
        if (raiz != null) {
            emOrdem(raiz.esquerda);
            System.out.print(raiz.valor + " ");
            emOrdem(raiz.direita);
        }
    }

    void preOrdem(No raiz) {
        if (raiz != null) {
            System.out.print(raiz.valor + " ");
            preOrdem(raiz.esquerda);
            preOrdem(raiz.direita);
        }
    }

    void posOrdem(No raiz) {
        if (raiz != null) {
            posOrdem(raiz.esquerda);
            posOrdem(raiz.direita);
            System.out.print(raiz.valor + " ");
        }
    }

    // Impressão visual da árvore (em níveis)
    void imprimirArvore() {
        if (raiz == null) {
            System.out.println("A árvore está vazia.");
            return;
        }

        Queue<No> fila = new LinkedList<>();
        fila.add(raiz);

        while (!fila.isEmpty()) {
            int nivel = fila.size();

            for (int i = 0; i < nivel; i++) {
                No atual = fila.poll();
                System.out.print(atual.valor + " ");

                if (atual.esquerda != null)
                    fila.add(atual.esquerda);
                if (atual.direita != null)
                    fila.add(atual.direita);
            }
            System.out.println(); // quebra de linha entre os níveis
        }
    }
}
