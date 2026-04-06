import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite algo: ");
        String verificarValor = scanner.nextLine();

        System.out.println();
        if (verificarValor.isBlank()){
            System.out.println("Dado inválido");
        } else {
            System.out.println(verificarValor);
        }

    }
}