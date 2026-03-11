package media;

import java.util.Scanner;

public class media {

    public static void main(String[] args) {

        String nome;
        float n1, n2, n3, media;

        Scanner lerDados = new Scanner(System.in);

        System.out.print("Informe o nome: ");
        nome = lerDados.nextLine();

        System.out.print("Informe a n1ª ");
        n1 = lerDados.nextFloat();

        System.out.print("Informe a n2ª ");
        n2 = lerDados.nextFloat();

        System.out.print("Informe a n3ª ");
        n3 = lerDados.nextFloat();

        media = (n1 + n2 + n3) / 3;
        
// sout tab - ("A media é: " + media);
        System.out.printf("\nSua media é: %.2f\n", media);
                

        lerDados.close();

    }

}
