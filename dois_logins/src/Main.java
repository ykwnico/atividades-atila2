import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual perfil deseja entrar?");
        System.out.println("Digite '1' - Para acessar o Login 1");
        System.out.println("Digite '2' - Para acessar o Login 2");
        int login = scanner.nextInt();
        scanner.nextLine(); //  pular linha para organização

        //Login
        System.out.println("Usuário: ");
        String usuario = scanner.nextLine();

        System.out.println("Senha: ");
        String senha = scanner.nextLine();

        switch (login) {
            case 1:
                if (usuario.equals("atila") && senha.equals("12345")) {
                    System.out.println("Seja bem vindo, Atila!");
                } else {
                    System.out.println("Usuário e senha não conferem.");
                }
                break;
            case 2:
                if (usuario.equals("oliv") && senha.equals("54321")) {
                    System.out.println("Seja bem vindo, Oliv!");
                } else {
                    System.out.println("Usuário e senha não conferem.");
                }
                break;
        }
    }

}