package usodoscanner;

import java.util.Scanner;

public class UsoDoScanner {

    //Inserindo método main
    public static void main(String[] args) {

        //Adicionar biblioteca
        Scanner sc = new Scanner(System.in);

        String nome;
        int idade;

        System.out.print("Informe o nome: ");
        nome = sc.nextLine();

        System.out.print("Informe a idade ");
        idade = sc.nextInt();

        System.out.println("O nome digitado é: " + nome);
        System.out.println("A idade digitada é: " + idade);
        
        sc.close();
    }

}
