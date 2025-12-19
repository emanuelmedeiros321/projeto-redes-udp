package br.com.votacao.cliente;

import br.com.votacao.comum.Config;
import javax.swing.*;
import java.awt.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class BotaoVotacao extends JFrame {
    
    // 1. Declarar os botões como campos da classe (private final)
    private final JButton btnFeliz;
    private final JButton btnNeutro;
    private final JButton btnTriste;
    
    // Flag de segurança para controle interno
    private boolean jaVotou = false; 

    public BotaoVotacao() {
        setTitle("Votação de Humor - Aluno");
        setSize(400, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 3, 10, 10));

        // 2. Inicializar os botões
        btnFeliz = new JButton("😊 Feliz");
        btnNeutro = new JButton("😐 Neutro");
        btnTriste = new JButton("☹️ Triste");

        // Estilização básica
        btnFeliz.setBackground(Color.GREEN);
        btnNeutro.setBackground(Color.YELLOW);
        btnTriste.setBackground(Color.ORANGE);

        add(btnFeliz);
        add(btnNeutro);
        add(btnTriste);

        // 3. Eventos: Agora todos chamam o método enviarVoto
        btnFeliz.addActionListener(e -> enviarVoto("FELIZ"));
        btnNeutro.addActionListener(e -> enviarVoto("NEUTRO"));
        btnTriste.addActionListener(e -> enviarVoto("TRISTE"));

        setLocationRelativeTo(null);
    }

    private void enviarVoto(String humor) {
        // Impede o envio se já votou (segurança extra)
        if (jaVotou) return; 

        try (DatagramSocket socket = new DatagramSocket()) {
            byte[] buffer = humor.getBytes();
            InetAddress endereco = InetAddress.getByName(Config.IP_SERVIDOR);
            
            DatagramPacket pacote = new DatagramPacket(buffer, buffer.length, endereco, Config.PORTA);
            socket.send(pacote);
            System.out.println("Voto enviado: " + humor);
            
            // 4. AÇÃO CRUCIAL: Marcar como votado e desabilitar os botões
            jaVotou = true;
            desabilitarBotoes();
            
        } catch (Exception e) {
            // Em caso de erro de rede, permite que o aluno tente votar novamente.
            JOptionPane.showMessageDialog(this, 
                "Erro ao enviar o voto: " + e.getMessage(), 
                "Erro de Rede", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void desabilitarBotoes() {
        btnFeliz.setEnabled(false);
        btnNeutro.setEnabled(false);
        btnTriste.setEnabled(false);
        
        // Atualiza o título para dar feedback ao usuário
        setTitle("Votação de Humor - Aluno (VOTO REGISTRADO)");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BotaoVotacao().setVisible(true));
    }
}
