# 🎮 Loja Virtual de Games em Java

Projeto acadêmico desenvolvido em Java para simulação de uma loja virtual de games, aplicando os conceitos de **Programação Orientada a Objetos** e **Interface Gráfica** com Swing.

---

## 📋 Funcionalidades

### ✅ Obrigatórias
- [x] Listagem de games disponíveis
- [x] Seleção e compra de games
- [x] Validação de saldo do cliente
- [x] Atualização do carrinho em tempo real
- [x] Exibição do saldo atualizado

### 🎯 Opcionais
- [ ] Adicionar fundos à conta
- [ ] Filtros por categoria/preço
- [ ] Sistema de avaliação
- [ ] Persistência em arquivo

---

## 🛠️ Tecnologias Utilizadas

- **Java SE** (JDK 8 ou superior)
- **Swing** (Interface Gráfica)
- **Paradigma OO** (Encapsulamento, Associações, Construtores)

---

## 🏗️ Estrutura do Projeto

projeto-loja-games/
│
├── Game.java 
├── Cliente.java
├── LojaVirtualGames.java 
└── README.md 


### 📦 Classes Implementadas

#### 1. `Game.java`
Representa um jogo com:
- Nome, preço, categoria, classificação etária
- Getters e setters validados
- Método `toString()` para exibição

#### 2. `Cliente.java`
Representa um cliente com:
- Nome, email, saldo
- Lista de games comprados
- Método `comprarGame()` com validação de saldo

#### 3. `LojaVirtualGames.java`
Interface gráfica com:
- Lista de games disponíveis
- Carrinho de compras
- Atualização em tempo real
- Mensagens de erro/sucesso

---

## 🚀 Como Executar

### Pré-requisitos
- JDK 8+ instalado
- Terminal ou IDE configurada

### Compilação e Execução
```bash
# Compilar todos os arquivos
javac *.java

# Executar a aplicação
java LojaVirtualGames