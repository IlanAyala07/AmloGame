package Main;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.Rectangle;
import java.awt.geom.Area;

/**
 * 
 * @Ilan Ayala Morales
 * @version 06/12/2022
 */ 
public class Amlo
{
   public static int x = 10; //manipula el personaje
   public static int y = 10;
   
     public void paint(Graphics g)
    {
        ImageIcon amlo = new ImageIcon(getClass().getResource("../Images/amlo.png")); //Metodo paint que pinta el personaje y el lugar donde se esconde
        g.drawImage(amlo.getImage(),x,y,300,300,null);
        
        ImageIcon puerta = new ImageIcon(getClass().getResource("../Images/puerta.png"));
        g.drawImage(puerta.getImage(),450,350,300,300,null);
    }
    
    /**
     * Método que cambia el valor de KeyPressed
     *Se encarga del movimiento
     */
    public void keyPressed(KeyEvent e)
    {
        if (e.getKeyCode() == 37) //Es tecla izquierda
        {
            if (x > -80)
            {
                x = x - 10;
            }           
        }
        if (e.getKeyCode() == 38) //Es tecla arriba
        {
            if (y > -70)
            {
                y = y-10;
            }           
        }
        if (e.getKeyCode() == 39) //Es tecla derecha
        {
            if (x < 525)
            {
                x = x + 10;
            }           
        }
        if (e.getKeyCode() == 40) //Hacia abajo
        {
            if (y < 470)
            {
                y = y + 10;
            }           
        }           
    }
    
    //checar los limites para mi personaje
    public Ellipse2D getBoundsAmlo()
    {
        return new Ellipse2D.Double(x+10,y+30,80,40);
    }
    //Metodo que compara si nuetsro personaje se situa en el mismo lugar que nuestro escondite
     public boolean finished()
    {
        Rectangle rectangle = new Rectangle(400,400,300,300);
        Area rectangleArea = new Area(rectangle);
        return rectangleArea.contains(getBoundsAmlo().getBounds());
        
    }   
}