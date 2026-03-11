import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {
        // Criando o objeto scanner para ler dados do terminal
        // Locale.US para garantir que o double aceite ponto (.) como separador decimal
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        // Declaração das variáveis
        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        // Entrada de dados via terminal
        System.out.println("Por favor, digite o número da Agência !");
        agencia = scanner.next(); // Lê a String da agência (ex: 067-8)

        System.out.println("Por favor, digite o número da Conta !");
        numero = scanner.nextInt(); // Lê o número inteiro

        scanner.nextLine(); // Limpa o buffer de leitura do teclado

        System.out.println("Por favor, digite o seu Nome Completo !");
        nomeCliente = scanner.nextLine(); // Lê o nome completo (String)

        System.out.println("Por favor, digite o Saldo da conta !");
        saldo = scanner.nextDouble(); // Lê o saldo decimal

        // Exibindo a mensagem final formatada
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia + ", conta " + numero + " e seu saldo " + saldo + " já está disponível para saque.");

        // Fechando o scanner
        scanner.close();
    }
}
