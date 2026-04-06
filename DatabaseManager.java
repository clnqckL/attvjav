package br.edu.exercicio;

import java.util.ArrayList;
import java.util.List;

// --- PADRÕES DE PROJETO (INTERFACES) ---

// Strategy: Para validar sem sujar o banco
interface ValidadorStrategy {
    boolean validar(String nome, String email);
}

// Factory Method: Para criar conexões sem URL fixa (Hardcoded)
interface ConnectionFactory {
    void conectar();
}

// Observer: Para logs sem usar System.out direto no banco
interface DatabaseObserver {
    void notificar(String mensagem);
}

// --- CLASSE PRINCIPAL REFATORADA ---

public class DatabaseManager {
    private static DatabaseManager instance;
    private List<String> usuarios;
    private List<DatabaseObserver> observadores = new ArrayList<>();

    // O construtor agora recebe a Factory (Injeção de Dependência)
    private DatabaseManager(ConnectionFactory factory) {
        this.usuarios = new ArrayList<>();
        factory.conectar();
    }

    // Singleton com suporte à Factory
    public static DatabaseManager getInstance(ConnectionFactory factory) {
        if (instance == null) {
            instance = new DatabaseManager(factory);
        }
        return instance;
    }

    public void adicionarObservador(DatabaseObserver obs) {
        observadores.add(obs);
    }

    private void avisar(String msg) {
        for (DatabaseObserver obs : observadores) obs.notificar(msg);
    }

    // Agora recebe um Strategy para validar
    public void adicionarUsuario(String nome, String email, ValidadorStrategy validador) {
        if (validador.validar(nome, email)) {
            usuarios.add(nome + " (" + email + ")");
            avisar("[DB] Usuário salvo: " + nome);
        } else {
            avisar("[ERRO] Falha na validação de: " + nome);
        }
    }

    public List<String> getUsuarios() {
        return usuarios;
    }
}