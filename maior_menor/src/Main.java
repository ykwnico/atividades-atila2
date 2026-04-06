import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n1 = scanner.nextInt();
        int n2 = scanner.nextInt();
        int n3 = scanner.nextInt();
        int n4 = scanner.nextInt();

        var numeros = new ArrayList<Integer>();

        numeros.add(n1);
        numeros.add(n2);
        numeros.add(n3);
        numeros.add(n4);

        Collections.sort(numeros);

        System.out.println(numeros);
        int soma = numeros.stream().mapToInt(Integer:: intValue).sum();
        double media = (double) soma / numeros.size();

        System.out.println("O maior: "+ numeros.getLast());
        System.out.println("O menor: " + numeros.getFirst());
        System.out.println("Soma de todos os números: " + soma);
        System.out.println("Media de todos os números: "  + media);

    }
}