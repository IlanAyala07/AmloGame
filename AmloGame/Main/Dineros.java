package Main;
import java.awt.Graphics;
import javax.swing.ImageIcon;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

/**
 * 
 * @Ilan Ayala Morales
 * @version 06/12/2022
 */ 
public class Dineros
{
    //4 objetos y sus posiciones
    public Game game;
    public static int score = 0; //puntos que hacen los objetos
    public static int level = 1; //Nivel del juego
    
    public static int xDinero1 = 350;
    public static int yDinero1 = 700;
    Area s1;
    public static int xDinero2 = 700;
    public static int yDinero2 = 350;
    Area s2;
    public static int xDinero3 = -20;
    public static int yDinero3 = 650;
    Area s3;
    public static int xDinero4 = 500;
    public static int yDinero4 = -20;
    Area s4;
    //coordenadas de inicio y fin
    private Area areaDinero;
    int startX = 0;
    int startY = 0;
    int endX=700;
    int endY=700;
    int vel = 2;
    //constructor variable tipo game
    public Dineros(Game game)
    {
        this.game = game;
    }
    //metodo paint que pinta el dinero
    public void paint(Graphics g)
    {
        ImageIcon dinero = new ImageIcon(getClass().getResource("../Images/dinero.png"));
        //niveles en los que salen los billetes
        if(level>=1)
        {
         g.drawImage(dinero.getImage(),xDinero1,yDinero1,150,150,null);   
        }
        if(level>=2)
        {
         g.drawImage(dinero.getImage(),xDinero2,yDinero2,150,150,null);   
        }
        if(level>=3)
        {
         g.drawImage(dinero.getImage(),xDinero3,yDinero3,150,150,null);   
        }
        if(level>=4)
        {
         g.drawImage(dinero.getImage(),xDinero4,yDinero4,150,150,null);   
        }
        
    }
    //Metodo verdadero falso para el choque, si se junta el area del personaje con el del dinero CHOCAN
    public boolean collision()
    {
      Area characterArea = new Area(this.game.amlo.getBoundsAmlo());
      characterArea.intersect(getBoundsDinero());
      return !characterArea.isEmpty();
    }
    
    public int getScore()
    {
        return this.score;
    }
    
    public int getLevel()
    {
        return this.level;
    }
    
    //Metodo para ver donde esta posicionado el dinero en el JFrame
    public Area getBoundsDinero()
    {
        
        Ellipse2D dinero1,dinero2,dinero3,dinero4 = new Ellipse2D.Double(xDinero1,yDinero1,50,50);
        s4 = new Area(dinero4);
        areaDinero = s4;
        //Metodos que identifican en que nivel estoy
        if(level >= 1)
        {
            dinero1 = new Ellipse2D.Double(xDinero1,yDinero1,50,50);
            s1 = new Area(dinero1);
            areaDinero.add(s1);
        }
        
       if(level >= 2)
        {
            dinero2 = new Ellipse2D.Double(xDinero2,yDinero2,50,50);
            s2 = new Area(dinero2);
            areaDinero.add(s2);
        }
        
       if(level >= 3)
        {
            dinero3 = new Ellipse2D.Double(xDinero3,yDinero3,50,50);
            s3 = new Area(dinero3);
            areaDinero.add(s3);
        }
        
       if(level >= 1)
        {
            dinero4 = new Ellipse2D.Double(xDinero4,yDinero4,50,50);
            s4 = new Area(dinero4);
            areaDinero.add(s4);
        }
        
        
        return areaDinero;
    }
    //Metodo para poder mover el personaje
    public void move()
    {
        if(collision())
        {
            game.collided = true;
        }
        if(game.amlo.finished())
        {
            level++;
            Amlo.x = 10;
            Amlo.y = 10;
            yDinero1 = 700;
                xDinero1 = (int)(Math.random()*(endX-startX)+startX);
                xDinero2 = 700;
                yDinero2 = (int)(Math.random()*(endY-startY)+startY);
                xDinero3 = -30;
                yDinero3 = (int)(Math.random()*(endY-startY)+startY);
                yDinero4 = -30;
                xDinero4 = (int)(Math.random()*(endX-startX)+startX);
        }
        
        if(level >= 1)
        {
            if(yDinero1 == -30)
            {
                yDinero1 = 700;
                xDinero1 = (int)(Math.random()*(endX-startX)+startX);
                score++;
            }
            else
            {
                yDinero1-= vel ;
            }
        }
        
        if(level >= 2)
        {
            if(xDinero2 == 0)
            {
                xDinero2 = 700;
                yDinero2 = (int)(Math.random()*(endY-startY)+startY);
                score++;
            }
            else
            {
                xDinero2-= vel ;
            }
        }
        
        if(level >= 3)
        {
            if(xDinero3 == 700)
            {
                xDinero3 = -30;
                yDinero3 = (int)(Math.random()*(endY-startY)+startY);
                score++;
            }
            else
            {
                xDinero3+= vel ;
            }
        }
        
        if(level >= 4)
        {
            if(yDinero4 == 700)
            {
                yDinero4 = -30;
                xDinero4 = (int)(Math.random()*(endX-startX)+startX);
                score++;
            }
            else
            {
                yDinero4+= vel ;
            }
        }
        
    }
}
