package Main;
import javax.swing.JFrame;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JOptionPane;
import java.awt.Rectangle;

/**
 * @Ilan Ayala Morales
 * 06/12/2022
 */
public class Game extends JPanel
{
    public static boolean collided = false;
    Amlo amlo = new Amlo();
    Dineros dinero = new Dineros(this);
    Rectangle rectangle = new Rectangle();
//constructor para mandar a escuchar las teclas de direccion
    public Game()
    {
        addKeyListener(new KeyListener()
        {
            @Override
            public void keyReleased(KeyEvent e)
            {
                
            }
            @Override
            public void keyPressed(KeyEvent e)
            {
               amlo.keyPressed(e);
            }
            @Override
            public void keyTyped(KeyEvent e)
            {
                
            }
        }
        );
        setFocusable(true);
        
    }
//Metodo paint para pintar el fondo de mi juego 
//Variables para letrero SCORE
//Variables para pintar a personaje y su colisionador en la pantalla ṕrincipal
    public void paint(Graphics g)
    {
        super.paint(g);
        ImageIcon fondo = new ImageIcon(getClass().getResource("../Images/fondo.png"));
        g.drawImage(fondo.getImage(),0,0, getWidth(), getHeight(), this);
        Font fontScore = new Font("Arial",Font.BOLD,35);
        g.setFont(fontScore);
        
        g.setColor(Color.white);
        g.drawString("Score:"+dinero.getScore(),0,25);
        g.drawString("Level:"+dinero.getLevel(),140,25);
        amlo.paint(g);
        dinero.paint(g);
        dinero.move();
        g.dispose();
    }
    //Metodo principal
    //definel tamaño de ventana, que se pueda visualizar h se puedad abrir y cerrar
    public static void main(String[] args)
    {
        
        JFrame window=new JFrame("The Game");
        Game game = new Game();
        window.add(game);
        window.setSize(700,700);
        window.setVisible(true);
        window.setLocationRelativeTo(null);
        window.setResizable(false);
        
         while(true) //while que nos permite determinar lo que pasa despues de que el personaje choca
        {
            if(collided || Dineros.level==5)
            {
                if(Dineros.level==5)
                {
                    JOptionPane.showMessageDialog(null,"¡felicidades! Derrotaste a la corrupcion");
                }
                int resetGame = JOptionPane.showConfirmDialog(null,"¿Quieres reiniciar?","Te volviste corrupto",JOptionPane.YES_NO_OPTION);
                if(resetGame==0)
                {
                    
                    Dineros.xDinero1 = 150;
                    Dineros.yDinero1 = 500;
                    
                    Dineros.xDinero2 = 500;
                    Dineros.yDinero2 = 150;
                    
                    Dineros.xDinero3 = -20;
                    Dineros.yDinero3 = 600;
                    
                    Dineros.xDinero4 = 500;
                    Dineros.yDinero4 = -20;
            
                    Dineros.level = 1;
                    Dineros.score = 0;
                    Amlo.x = 10;
                    Amlo.y = 10;
                    collided = false;
                }
                else if(resetGame ==1)
                {
                    System.exit(0);
                }
            }
            
            try
            {
                Thread.sleep(10);
            }
            catch(InterruptedException ex)
            {
                System.out.println(ex.toString());
            }
            game.repaint();
        }
        
    }
}