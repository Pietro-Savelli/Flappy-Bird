package flappyBird1;

import java.awt.Color;
import java.awt.Component;   // Classe base dei componenti AWT (qui non usata direttamente)
import java.awt.Graphics;    // Classe usata per disegnare su componenti
import java.awt.Rectangle;
import java.awt.event.ActionEvent;   // Evento generato da Timer o bottoni
import java.awt.event.ActionListener; // Interfaccia che ascolta e gestisce gli eventi

import javax.swing.Timer;    // Timer di Swing: genera eventi ad intervalli regolari
import javax.swing.JFrame;   // Finestra principale Swing

// Classe principale del gioco, implementa ActionListener per gestire gli eventi del Timer
public class FlappyBird implements ActionListener{

    // Variabile statica per tenere un'istanza del gioco
    public static FlappyBird flappyBird;

    // Renderer è un pannello che si occupa del disegno
    private Renderer renderer;
    private Rectangle bird;
    

    // Costanti che definiscono dimensioni della finestra
    public final static int WIDTH = 800; 
    public final static int HEIGHT = 800;

    // Costruttore: crea la finestra e avvia il gioco
    public FlappyBird() {

        JFrame jframe = new JFrame(); // crea la finestra principale
        Timer timer = new Timer(20, this);// Timer che scatta ogni 20 ms e richiama actionPerformed(this)
        renderer = new Renderer(); // pannello grafico personalizzato

        
        jframe.add(renderer);// Aggiunge il pannello renderer alla finestra
        jframe.setDefaultCloseOperation(jframe.EXIT_ON_CLOSE);// Imposta che cliccando la X il programma termina
        jframe.setSize(WIDTH, HEIGHT);// Dimensioni della finestra
        jframe.setResizable(false);// L'utente non può ridimensionare la finestra
        jframe.setVisible(true);// Rende visibile la finestra
        bird = new Rectangle(WIDTH/2-10, HEIGHT/2-10, 20, 20);

        timer.start();// Avvia il timer → ogni 20 ms chiama actionPerformed
    }

    // Metodo (non usato davvero da Swing in questo modo!)
    // In Swing si dovrebbe ridefinire paintComponent(Graphics g) dentro Renderer.
    public void repaint(Graphics g) {
    	
    	//sfondo
    	g.setColor(Color.blue);
    	g.fillRect(0, 0, WIDTH, HEIGHT);
    	
    	//pavimento
    	g.setColor(Color.ORANGE);
    	g.fillRect(0, HEIGHT-150, WIDTH, 150);
    	
    	//grass 
    	g.setColor(Color.green);
    	g.fillRect(0, HEIGHT-160, WIDTH, 20);
    	
    	//bird
    	g.setColor(Color.red);
    	g.fillRect(bird.x, bird.y, bird.width, bird.height);
    }

    // Metodo chiamato automaticamente dal Timer ogni 20 ms
    @Override
    public void actionPerformed(ActionEvent e) {
        renderer.repaint(); // forza il ridisegno del pannello Renderer
    }

    // Punto di ingresso del programma
    public static void main(String[] str) {

        flappyBird = new FlappyBird(); // Crea un'istanza del gioco e apre la finestra
    }
}
