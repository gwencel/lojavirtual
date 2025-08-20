import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class LojaVirtualGames extends JFrame {
    private JList<Game> listaGames;
    private JTextArea areaCarrinho;
    private Cliente clienteAtual;
    private DefaultListModel<Game> modeloLista;
    private JLabel labelSaldo;

    public LojaVirtualGames() {
        setTitle("Loja de Games - Java OOP");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        clienteAtual = new Cliente("Usuário", "usuario@email.com", 500.0);
        inicializarComponentes();
        criarGamesIniciais();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void inicializarComponentes() {
        // Painel superior com informações do cliente
        JPanel painelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel labelCliente = new JLabel("Cliente: " + clienteAtual.getNome());
        labelSaldo = new JLabel("Saldo: R$ " + clienteAtual.getSaldo());
        painelSuperior.add(labelCliente);
        painelSuperior.add(labelSaldo);

        // Lista de games
        modeloLista = new DefaultListModel<>();
        listaGames = new JList<>(modeloLista);
        listaGames.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollLista = new JScrollPane(listaGames);
        scrollLista.setPreferredSize(new Dimension(400, 300));

        // Botão de compra
        JButton btnComprar = new JButton("Comprar Game");
        btnComprar.addActionListener(e -> comprarGameSelecionado());

        // Área do carrinho
        areaCarrinho = new JTextArea(10, 30);
        areaCarrinho.setEditable(false);
        JScrollPane scrollCarrinho = new JScrollPane(areaCarrinho);

        // Organização dos painéis
        JPanel painelEsquerda = new JPanel(new BorderLayout());
        painelEsquerda.add(new JLabel("Games Disponíveis"), BorderLayout.NORTH);
        painelEsquerda.add(scrollLista, BorderLayout.CENTER);

        JPanel painelCentro = new JPanel(new FlowLayout());
        painelCentro.add(btnComprar);

        JPanel painelDireita = new JPanel(new BorderLayout());
        painelDireita.add(new JLabel("Seu Carrinho"), BorderLayout.NORTH);
        painelDireita.add(scrollCarrinho, BorderLayout.CENTER);

        add(painelSuperior, BorderLayout.NORTH);
        add(painelEsquerda, BorderLayout.WEST);
        add(painelCentro, BorderLayout.CENTER);
        add(painelDireita, BorderLayout.EAST);
    }

    private void criarGamesIniciais() {
        Game g1 = new Game("Minecraft", 99.99, "Aventura", 10);
        Game g2 = new Game("The Witcher 3", 199.99, "RPG", 18);
        Game g3 = new Game("FIFA 21", 249.99, "Esporte", 0);
        Game g4 = new Game("Fortnite", 0.0, "Battle Royale", 12);

        modeloLista.addElement(g1);
        modeloLista.addElement(g2);
        modeloLista.addElement(g3);
        modeloLista.addElement(g4);
    }

    private void comprarGameSelecionado() {
        Game gameSelecionado = listaGames.getSelectedValue();
        if (gameSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um game para comprar.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean compraRealizada = clienteAtual.comprarGame(gameSelecionado);
        if (compraRealizada) {
            JOptionPane.showMessageDialog(this, "Compra realizada: " + gameSelecionado.getNome(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            atualizarInterface();
        } else {
            JOptionPane.showMessageDialog(this, "Saldo insuficiente para comprar: " + gameSelecionado.getNome(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarInterface() {
        labelSaldo.setText("Saldo: R$ " + clienteAtual.getSaldo());
        areaCarrinho.setText("");
        for (Game g : clienteAtual.getGamesComprados()) {
            areaCarrinho.append(g.getNome() + " - R$ " + g.getPreco() + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LojaVirtualGames());
    }
}