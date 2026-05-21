package arquivos;


import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class BinarioLerDados {

    public static void main(String[] args) throws IOException {
        String nome;
        char sexo;
        int idade, altura;
        double pc;  // peso corporal
        double GEB; // gasto energético basal

        FileInputStream arq = new FileInputStream("c:\\arquivo.dat");
        DataInputStream lerArq = new DataInputStream(arq);

        nome = lerArq.readUTF();
        sexo = lerArq.readChar();
        idade = lerArq.readInt();
        pc = lerArq.readDouble();
        altura = lerArq.readInt();

        // calculando o gasto energético basal
        if ((sexo == 'M') || (sexo == 'm')) {
            GEB = 66.47 + (13.75 * pc) + (5 * altura) - (6.76 * idade);
        } else {
            GEB = 655.1 + (9.56 * pc) + (1.85 * altura) - (4.67 * idade);
        }

        System.out.println("Nome..................: " + nome);
        System.out.println("Sexo..................: " + sexo);
        System.out.println("Idade.................: " + idade + " anos");
        System.out.printf("Peso Corporal.........: %.2f kgs\n", pc);//para aparecer 2 digitos depois da virgula
        System.out.println("Altura................: " + altura + "cm");
        System.out.println("Gasto Energético Basal: " + GEB + " kcal/dia");

        arq.close();
    }
}
