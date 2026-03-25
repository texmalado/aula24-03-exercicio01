import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // Nome: Rafael Caetano Braga
        // Matrícula: 1261937255
        
        Scanner scanner = new Scanner(System.in);

        int num1;
        
        System.out.println("Digite um número inteiro: ");
        num1 = scanner.nextInt();
        
        if (num1 % 2 == 0)
            System.out.printf("%d é par",num1);
        else
            System.out.printf("%d é ímpar",num1);
    }
}
