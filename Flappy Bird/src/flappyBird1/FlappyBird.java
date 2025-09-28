package flappyBird1;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;    // Classe usata per disegnare su componenti
import java.awt.Rectangle;
import java.awt.event.ActionEvent;   // Evento generato da Timer o bottoni
import java.awt.event.ActionListener; // Interfaccia che ascolta e gestisce gli eventi
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JFrame;   // Finestra principale Swing
import javax.swing.Timer;    // Timer di Swing: genera eventi ad intervalli regolari

// Classe principale del gioco, implementa ActionListener per gestire gli eventi del Timer
public class FlappyBird implements ActionListener, MouseListener{

	// Variabile statica per tenere un'istanza del gioco
	public static FlappyBird flappyBird;

	// Renderer è un pannello che si occupa del disegno
	private Renderer renderer;
	private Rectangle bird;
	private ArrayList<Rectangle> columns;
	private Random random;


	// Costanti che definiscono dimensioni della finestra
	public final static int WIDTH = 1400; 
	public final static int HEIGHT = 700; //da aumentare 
	public int motion = 0;
	public int tik = 0;

	private boolean gemeOver;

	private boolean started; // PROVA A FARE SENZA QUESTO BOOLEANO

	private int score;

	// Costruttore: crea la finestra e avvia il gioco
	public FlappyBird() {

		JFrame jframe = new JFrame(); // crea la finestra principale
		Timer timer = new Timer(20, this);// Timer che scatta ogni 20 ms e richiama actionPerformed(this)
		renderer = new Renderer(); // pannello grafico personalizzato


		jframe.add(renderer);// Aggiunge il pannello renderer alla finestra
		jframe.setDefaultCloseOperation(jframe.EXIT_ON_CLOSE);// Imposta che cliccando la X il programma termina
		jframe.setTitle("Flappy Bird");
		jframe.addMouseListener(this);
		jframe.setSize(WIDTH, HEIGHT);// Dimensioni della finestra
		jframe.setResizable(false);// L'utente non può ridimensionare la finestra
		jframe.setVisible(true);// Rende visibile la finestra
		random = new Random();
		bird = new Rectangle(WIDTH/2-10, HEIGHT/2-10, 20, 20);
		columns = new ArrayList<Rectangle>();
		
		addColumn(true);
		addColumn(true);
		addColumn(true);
		addColumn(true);
		addColumn(true);
		addColumn(true);

		timer.start();// Avvia il timer → ogni 20 ms chiama actionPerformed
	}

	public void addColumn(boolean start) {
		int space = 300;
		int width = 100;
		int height = 50+random.nextInt(300);
		if(start) {
			columns.add(new Rectangle(WIDTH+width+columns.size()*300, HEIGHT-height-120, width, height));
			columns.add(new Rectangle(WIDTH+width+(columns.size()-1)*300, 0, width, HEIGHT-height-space));
		}
		else {
			columns.add(new Rectangle(columns.get(columns.size()-1).x + 600, HEIGHT-height-120, width, height));
			columns.add(new Rectangle(columns.get(columns.size()-1).x, 0, width, HEIGHT-height-space));
		}

	}


	public void paintColumn(Graphics g, Rectangle column) {
		g.setColor(Color.green.darker());
		g.fillRect(column.x, column.y, column.width, column.height);

	}

	public void repaint(Graphics g) {

		//sfondo
		g.setColor(Color.cyan);
		g.fillRect(0, 0, WIDTH, HEIGHT);

		//pavimento
		g.setColor(Color.ORANGE);
		g.fillRect(0, HEIGHT-120, WIDTH, 120);

		//grass 
		g.setColor(Color.green);
		g.fillRect(0, HEIGHT-120, WIDTH, 20);

		//bird
		g.setColor(Color.red);
		g.fillRect(bird.x, bird.y, bird.width, bird.height);
		
		//colonne
		for(Rectangle c : columns) {
			paintColumn(g, c);
		}
		
		//start e fine
		g.setColor(Color.MAGENTA);
		g.setFont(new Font("Arial", 1, 100));
		if(!started)
			g.drawString("Clicca per iniziare", WIDTH/2-400, HEIGHT/2);
		
		if(gemeOver)
			g.drawString("GAME OVER!!!", WIDTH/2-400, HEIGHT/2);
	}

	// Metodo chiamato automaticamente dal Timer ogni 20 ms
	@Override
	public void actionPerformed(ActionEvent e) {
		
		int speed = 15;
		tik++;
		
		if(started) {
			for(int i=0; i<columns.size(); i++) {
				Rectangle column = columns.get(i);
				column.x -= speed;
			}
			
			if(tik%2==0 && motion<15) {
				motion+=2;
			}
			
			for(int i=0; i<columns.size(); i++) {
				Rectangle column = columns.get(i);
				
				if(column.width+column.x < 0) {
					columns.remove(column);
					
					if(column.y == 0) {
						addColumn(false);
					}
				}
					
			}
			
			bird.y += motion;
			for(Rectangle column : columns) {
				if(column.intersects(bird)) {
					gemeOver = true;
					bird.x = column.x - bird.width;
				}
					
				
			}
			
			if(bird.y>HEIGHT-120 || bird.y<0) {
				gemeOver = true;
			}
			
			if(gemeOver)
				bird.y = HEIGHT-120-bird.height;
		}
		
		renderer.repaint(); // forza il ridisegno del pannello Renderer
	}

	// Punto di ingresso del programma
	public static void main(String[] str) {

		flappyBird = new FlappyBird(); // Crea un'istanza del gioco e apre la finestra
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		jump();
	}

	private void jump() {
		if(gemeOver) {
			bird = new Rectangle(WIDTH/2-10, HEIGHT/2-10, 20, 20);
			columns.clear();
			motion = 0;
			score = 0;
			
			addColumn(true);
			addColumn(true);
			addColumn(true);
			addColumn(true);
			addColumn(true);
			addColumn(true);
			gemeOver = false;
		}
			
		if(!started) {
			started = true;
		}
		else if(!gemeOver) {
			if(motion>0) {
				motion = 0;
			}
			motion -=10;
			
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
