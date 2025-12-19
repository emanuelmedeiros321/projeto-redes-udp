package br.com.votacao.servidor;

import javax.swing.*;
import java.awt.*;

public class GraficoBarras extends JPanel {
    private int feliz, neutro, triste;

    public void atualizar(int f, int n, int t) {
        this.feliz = f;
        this.neutro = n;
        this.triste = t;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int largura = getWidth() / 3;
        int maxVotos = Math.max(1, Math.max(feliz, Math.max(neutro, triste)));
        int alturaTotal = getHeight() - 50;

        // Desenhar Barras
        desenharBarra(g, 0, feliz, "Feliz", Color.GREEN, maxVotos, largura, alturaTotal);
        desenharBarra(g, largura, neutro, "Neutro", Color.YELLOW, maxVotos, largura, alturaTotal);
        desenharBarra(g, largura * 2, triste, "Triste", Color.ORANGE, maxVotos, largura, alturaTotal);
    }

    private void desenharBarra(Graphics g, int x, int valor, String label, Color cor, int max, int l, int h) {
        int alturaBarra = (valor * h) / max;
        g.setColor(cor);
        g.fillRect(x + 10, h - alturaBarra + 20, l - 20, alturaBarra);
        g.setColor(Color.BLACK);
        g.drawRect(x + 10, h - alturaBarra + 20, l - 20, alturaBarra);
        g.drawString(label + ": " + valor, x + 30, h + 40);
    }
}