import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Conta> contas = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Sistema de Contas (ArrayList) ===");

        boolean running = true;
        while (running) {
            menu();
            int opcao = lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> transferir();
                case 5 -> listarContas();
                case 6 -> extrato();
                case 0 -> {
                    running = false;
                    System.out.println("Encerrando...");
                }
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        }
    }

    private static void menu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1 - Criar conta");
        System.out.println("2 - Depositar");
        System.out.println("3 - Sacar");
        System.out.println("4 - Transferir");
        System.out.println("5 - Listar contas");
        System.out.println("6 - Extrato");
        System.out.println("0 - Sair");
    }

    private static void criarConta() {
        int numero = lerInt("Número da conta: ");
        if (buscarConta(numero).isPresent()) {
            System.out.println("Já existe uma conta com esse número.");
            return;
        }
        System.out.print("Nome do titular: ");
        String nome = scanner.nextLine().trim();
        System.out.print("CPF do titular: ");
        String cpf = scanner.nextLine().trim();
        System.out.print("Telefone do titular: ");
        String telefone = scanner.nextLine().trim();
        Titular titular = new Titular(nome, cpf, telefone);
        System.out.print("Agência: ");
        String agencia = scanner.nextLine().trim();
        System.out.print("Banco: ");
        String banco = scanner.nextLine().trim();
        Conta conta = new Conta(titular, agencia, banco, numero);
        contas.add(conta);
        System.out.println("Conta criada: " + conta);
    }

    private static void depositar() {
        Conta conta = selecionarConta("Digite o número da conta para depósito: ");
        if (conta == null) {
            return;
        }
        double valor = lerDouble("Valor a depositar: ");
        if (conta.depositar(valor)) {
            System.out.println("Depósito realizado. " + conta);
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    private static void sacar() {
        Conta conta = selecionarConta("Digite o número da conta para saque: ");
        if (conta == null) {
            return;
        }
        double valor = lerDouble("Valor a sacar: ");
        if (conta.sacar(valor)) {
            System.out.println("Saque realizado. " + conta);
        } else {
            System.out.println("Falha no saque (valor inválido ou saldo insuficiente).");
        }
    }

    private static void transferir() {
        Conta origem = selecionarConta("Número da conta de origem: ");
        if (origem == null) {
            return;
        }
        Conta destino = selecionarConta("Número da conta de destino: ");
        if (destino == null) {
            return;
        }
        double valor = lerDouble("Valor a transferir: ");
        if (origem.transferir(valor, destino)) {
            System.out.println("Transferência concluída.");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido.");
        }
    }

    private static void listarContas() {
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada.");
            return;
        }
        System.out.println("Contas cadastradas:");
        contas.forEach(System.out::println);
    }

    private static void extrato() {
        Conta conta = selecionarConta("Digite o número da conta para extrato: ");
        if (conta == null) {
            return;
        }
        System.out.println("Extrato: " + conta.extrato());
    }

    private static Optional<Conta> buscarConta(int numero) {
        return contas.stream().filter(c -> c.getNroConta() == numero).findFirst();
    }

    private static Conta selecionarConta(String prompt) {
        int numero = lerInt(prompt);
        Optional<Conta> optional = buscarConta(numero);
        if (optional.isEmpty()) {
            System.out.println("Conta não encontrada.");
            return null;
        }
        return optional.get();
    }

    private static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Digite um valor numérico válido (ex: 100.50).");
            }
        }
    }
}
