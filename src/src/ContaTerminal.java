import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        System.out.println("Por favor, digite o seu nome");
        nomeCliente = scan.nextLine();
        System.out.println("Digite a sua agência");
        agencia = scan.nextLine();
        System.out.println("Digite o número da sua conta");
        numero = scan.nextInt();
        System.out.println("Digite o seu saldo");
        saldo = scan.nextDouble();

        System.out.printf("Olá %s, \n Obrigado por criar uma conta em nosso banco, sua agência é %s,\n conta: %d e seu saldo %.2f já está disponível para saque.", nomeCliente, agencia, numero, saldo);

        scan.close();

    }
}

