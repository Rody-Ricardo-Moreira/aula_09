/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.minhapilha;
import java.util.Scanner;

class MinhaPilha {
    private char[] itens;  // Array para armazenar os caracteres
    private int topo;      // Índice do topo

    // Construtor: define o tamanho da pilha
    MinhaPilha(int tamanho) {
        itens = new char[tamanho];
        topo = -1;
    }

    // Adiciona um caractere no topo
    void adicionar(char c) {
        if (topo < itens.length - 1) {
            topo++;
            itens[topo] = c;
        }
    }

    // Remove e retorna o caractere do topo
    char remover() {
        if (topo >= 0) {
            char c = itens[topo];
            topo--;
            return c;
        }
        return '\0'; // caso a pilha esteja vazia
    }

    // Verifica se está vazia
    boolean vazia() {
        return topo == -1;
    }
}

public class InverterPalavras {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite a frase: ");
        String frase = ler.nextLine();
        ler.close();

        // Divide em palavras (considera um ou mais espaços)
        String[] listaPalavras = frase.trim().split("\\s+");
        StringBuilder textoFinal = new StringBuilder();

        // Para cada palavra da lista
        for (String p : listaPalavras) {
            if (!p.isEmpty()) {
                MinhaPilha pilha = new MinhaPilha(p.length());

                // Coloca cada letra na pilha
                for (int i = 0; i < p.length(); i++) {
                    pilha.adicionar(p.charAt(i));
                }

                // Retira da pilha para inverter
                StringBuilder pInvertida = new StringBuilder();
                while (!pilha.vazia()) {
                    pInvertida.append(pilha.remover());
                }

                // Adiciona ao resultado
                if (textoFinal.length() > 0) {
                    textoFinal.append(" ");
                }
                textoFinal.append(pInvertida);
            }
        }

        // Mostra o resultado
        System.out.println("Resultado: " + textoFinal);
    }
}
