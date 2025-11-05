//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package arvore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();

        System.out.print("Digite seu RA: ");
        String ra = scanner.nextLine();

        // Inserir cada dígito do RA na árvore
        for (char c : ra.toCharArray()) {
            if (Character.isDigit(c)) {
                int valor = Character.getNumericValue(c);
                arvore.inserir(valor);
            }
        }

        System.out.println("\n--- Impressões da Árvore ---");
        System.out.print("Em ordem: ");
        arvore.emOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pré-ordem: ");
        arvore.preOrdem(arvore.raiz);
        System.out.println();

        System.out.print("Pós-ordem: ");
        arvore.posOrdem(arvore.raiz);
        System.out.println();

        System.out.println("\n--- Estrutura da Árvore (níveis) ---");
        arvore.imprimirArvore();

        scanner.close();
    }
}