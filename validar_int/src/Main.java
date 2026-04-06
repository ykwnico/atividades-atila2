import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite algum número: ");
        int verificarValor = Integer.parseInt(scanner.nextLine());

        System.out.println();
        if (verificarValor < 0 ){
            System.out.println("Dado inválido");
        } else {
            System.out.println(verificarValor);
        }


    }
}