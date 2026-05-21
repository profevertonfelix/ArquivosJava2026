/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arquivos;

/**
 *
 * @author profe
 */
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class BinarioGravacaoAleatoria {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        Scanner ler = new Scanner(System.in);
        String nome;
        double nota1, nota2;
        long n;

        RandomAccessFile diario = new RandomAccessFile("c:\\diario.dat", "rw");

        diario.seek(diario.length()); // posiciona o ponteiro de posição no final do arquivo
        n = (diario.length() / 56) + 1; // número do novo registro
        /* 56 representa o tamanho, em bytes, de um registro, sendo 20 caracteres para o campo 
           “nome”, que correspondem a 40 bytes, e dois double para os campos “nota1” e “nota2”, 
            que correspondem a 8 bytes cada, totalizando os 56 bytes*/
        while (true) {
            System.out.println(n+"o. registro-------------------------------");
            System.out.println("Informe o nome do aluno, FIM para encerrar:");
            nome = ler.nextLine();
            if (nome.equalsIgnoreCase("FIM")) {
                break;
            }

            System.out.println("Informe a 1a. nota: ");
            nota1 = ler.nextDouble();

            System.out.println("Informe a 2a. nota: ");
            nota2 = ler.nextDouble();

            ler.nextLine(); // esvazia o buffer do teclado

            gravarString(diario, nome, 20);
            //20 representa o tamanho do campo nome, para que todos tenham o mesmo espaço
            diario.writeDouble(nota1);
            diario.writeDouble(nota2);

            n = n + 1;
        }
        diario.close();
    }

    private static void gravarString(RandomAccessFile arq, String s, int tam) throws IOException {
        StringBuilder result = new StringBuilder(s);
        result.setLength(tam);
        arq.writeChars(result.toString());
    }
}
