/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arquivos;

import java.io.File;
import java.util.Scanner;

/**
 *
 * @author profe
 */
public class Arquivos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner ler = new Scanner(System.in);

        System.out.println("Informe o nome de um arquivo ou diretório:\n");
        String nome = ler.nextLine();

        File arquivo = new File(nome);
        if (arquivo.exists()) {
            if (arquivo.isFile()) {
                System.out.println("\nArquivo " + arquivo.getName() + " existe "
                        + "- tamanho: " + arquivo.length() + " bytes\n");
            } else {
                System.out.println("\nConteúdo do diretório:\n");
                String diretorio[] = arquivo.list();
                for (String item : diretorio) {
                    System.out.println(item);
                }
            }
        } else {
            System.out.println("Erro: arquivo ou diretório informado não existe!");
        }
    }

}
