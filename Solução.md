# 📘 Relatório de Refatoração: Singleton Acoplado

Este documento detalha as modificações realizadas no projeto para transformar o `DatabaseManager` de uma "Classe Deus" em um componente seguindo os padrões **GoF** (Gang of Four) e princípios **GRASP**.

## 🛠 Mudanças Realizadas

A refatoração focou em quatro pilares principais para resolver os problemas de **baixo coesão** e **alto acoplamento**:

### 1. Aplicação do Padrão Factory Method
* **Problema:** A URL do banco de dados estava fixada (*hardcoded*) dentro do `DatabaseManager`.
* **Solução:** Criada a interface `ConnectionFactory` e a implementação `SqliteFactory`. 
* **Resultado:** O `DatabaseManager` agora recebe uma fábrica no seu método `getInstance`. Isso permite trocar o banco de dados (ex: de SQLite para MySQL) sem alterar uma única linha de código do gerenciador.

### 2. Aplicação do Padrão Strategy
* **Problema:** O banco de dados continha regras de validação de usuários (nome e e-mail), misturando persistência com lógica de negócio.
* **Solução:** Implementada a interface `ValidadorStrategy`.
* **Resultado:** A lógica de validação foi movida para classes externas. O `DatabaseManager` apenas executa a estratégia de validação fornecida, respeitando o princípio de **Responsabilidade Única (SRP)**.

### 3. Aplicação do Padrão Observer
* **Problema:** O uso de `System.out` e métodos de relatório dentro do banco de dados acoplava o back-end à interface de console.
* **Solução:** Criada a interface `DatabaseObserver`.
* **Resultado:** O banco de dados agora apenas "notifica" eventos. O `LoggerConsole` reage a essas notificações. Se no futuro o sistema ganhar uma interface gráfica ou log em arquivo, basta adicionar um novo observador.

### 4. Melhoria na Coesão (GRASP)
* **Mudança:** O método `imprimirRelatorioUsuarios` foi removido do `DatabaseManager`.
* **Motivo:** Um banco de dados deve prover dados, não formatar relatórios para o usuário final. A responsabilidade de exibição foi movida para a classe `Main`.

---

## 🎓 Conclusões

A refatoração atingiu os seguintes objetivos:

1.  **Desacoplamento:** O `DatabaseManager` não cria mais suas dependências; ele as recebe (Injeção de Dependência).
2.  **Alta Coesão:** Cada classe agora possui uma responsabilidade clara e única.
3.  **Extensibilidade:** O sistema está aberto para expansão (novos bancos, novos validadores, novos tipos de log) mas fechado para modificação de código existente (**Open/Closed Principle**).
4.  **Testabilidade:** Com as dependências isoladas por interfaces, torna-se muito mais simples realizar testes unitários no componente de banco de dados.