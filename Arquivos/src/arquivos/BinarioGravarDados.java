
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class BinarioGravarDados {

    public static void main(String[] args) throws FileNotFoundException, IOException {
        Scanner ler = new Scanner(System.in);
        String nome;
        char sexo;
        int idade, altura;
        double pc; // peso corporal
        try (FileOutputStream arq = new FileOutputStream("C:\\arquivo.dat")) {
            DataOutputStream gravarArq = new DataOutputStream(arq);

            System.out.println("Informe o seu nome:");
            nome = ler.nextLine();

            System.out.println("Informe o seu sexo (M/F)...........: ");
            sexo = (char) System.in.read();

            System.out.println("Informe a sua idade................: ");
            idade = ler.nextInt();

            System.out.println("Informe o seu peso corporal (em kg): ");
            pc = ler.nextDouble();

            System.out.println("Informe a sua altura (em cm).......: ");
            altura = ler.nextInt();

            gravarArq.writeUTF(nome);
            gravarArq.writeChar(sexo);
            gravarArq.writeInt(idade);
            gravarArq.writeDouble(pc);
            gravarArq.writeInt(altura);
        }

        System.out.println("Dados gravados com sucesso em \"C:\\arquivo.dat\".");
    }
}
