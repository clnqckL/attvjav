package br.edu.exercicio;

import java.util.Scanner;

// --- IMPLEMENTAÇÕES DOS PADRÕES ---

class ValidadorPadrao implements ValidadorStrategy {
    public boolean validar(String nome, String email) {
        return nome != null && !nome.trim().isEmpty() && email.contains("@");
    }
}

class SqliteFactory implements ConnectionFactory {
    public void conectar() {
        // A URL fica aqui, protegida dentro da Factory
        System.out.println("[DB] Conectado ao SQLite (usuarios_exercicio.db)");
    }
}

class LoggerConsole implements DatabaseObserver {
    public void notificar(String mensagem) {
        System.out.println("[LOG EXTERNO] " + mensagem);
    }
}

// --- CLASSE MAIN ---

public class Main {
    public static void main(String[] args) {
        System.out.println("SISTEMA ACADÊMICO REFATORADO");

        // 1. Criamos os componentes (Desacoplamento)
        ConnectionFactory factory = new SqliteFactory();
        ValidadorStrategy validador = new ValidadorPadrao();
        DatabaseObserver logger = new LoggerConsole();

        // 2. Iniciamos o Singleton passando a Factory
        DatabaseManager dbManager = DatabaseManager.getInstance(factory);
        dbManager.adicionarObservador(logger);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        // 3. O banco agora usa o Strategy para validar e o Observer para logar
        dbManager.adicionarUsuario(nome, email, validador);

        // 4. Relatório (A lógica de impressão fica na Main, não no Banco!)
        System.out.println("\n--- RELATÓRIO DE USUÁRIOS ---");
        for (String u : dbManager.getUsuarios()) {
            System.out.println("- " + u.toUpperCase());
        }
        
        System.out.println("Fim da Execução.");
        scanner.close();
    }
}