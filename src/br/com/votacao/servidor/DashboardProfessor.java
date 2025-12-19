package br.com.votacao.servidor;

import br.com.votacao.comum.Config;
import javax.swing.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class DashboardProfessor extends JFrame {
    private int feliz = 0, neutro = 0, triste = 0;
    private GraficoBarras painelGrafico;

    public DashboardProfessor() {
        setTitle("Dashboard do Professor - Humor da Turma");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        painelGrafico = new GraficoBarras();
        add(painelGrafico);
        
        setLocationRelativeTo(null);
        
        // Iniciar thread para escutar o socket sem travar a UI
        new Thread(this::iniciarServidor).start();
    }

    private void iniciarServidor() {
        try (DatagramSocket socket = new DatagramSocket(Config.PORTA)) {
            byte[] buffer = new byte[1024];
            System.out.println("Servidor UDP iniciado na porta " + Config.PORTA);

            while (true) {
                DatagramPacket pacote = new DatagramPacket(buffer, buffer.length);
                socket.receive(pacote); // Espera por um voto
                
                String voto = new String(pacote.getData(), 0, pacote.getLength()).trim();
                processarVoto(voto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void processarVoto(String voto) {
       
    	if (voto.equals("FELIZ")) {
    	    feliz++;
    	} else if (voto.equals("NEUTRO")) {
    	    neutro++;
    	} else if (voto.equals("TRISTE")) {
    	    triste++;
    	}

        // Atualiza o gráfico na Thread do Swing
        SwingUtilities.invokeLater(() -> painelGrafico.atualizar(feliz, neutro, triste));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardProfessor().setVisible(true));
    }
}
