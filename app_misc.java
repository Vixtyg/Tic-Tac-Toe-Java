import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.atomic.AtomicInteger;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Arrays;

class Thing1 extends JButton implements ActionListener{
    private int counter=1;
    private int l=0;
    private  int ok;
    private ImageIcon framesX[]= new ImageIcon[21];
    private static int gridheight;
    private static int gridlength;
    private static int gridsquare;
    private ImageIcon framesO[]= new ImageIcon[31];
    private static ImageIcon blank;
    private static boolean clear;
    
    void getvalues(int ok){
     this.ok= ok;
     

    }
    void clear(int l){
        this.l=l;
    }
    void initialization(){
        blank = new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\transparentFrame");
        for (int i = 1; i<=30;i++){
            if (i>=10 && i<=20){
                framesX[i]=new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\Anim1\\00"+i+".png");
                framesO[i] = new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\Anim2\\00"+i+" (1).png");
            }
            if (i> 20){
                framesO[i] = new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\Anim2\\00"+i+" (1).png");
            }
            if (i<10){
                framesX[i]=new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\Anim1\\000"+i+".png");
                framesO[i] = new ImageIcon("C:\\Users\\Timur\\Downloads\\Animation_Folder\\Anim2\\000"+i+" (1).png");
            }
        }
        
        this.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent y){
        
            counter = 1;
            l=1;
          
            repaint(); 
            
        }});
    }
    void counter(int counter){
        this.counter=counter;
    }
    public void paintComponent(Graphics g){
        if (l==1){
            if(ok==1){
                super.paintComponent(g);
                if (counter<21){
                    framesX[counter].setImage(framesX[counter].getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT));
                    framesX[counter].paintIcon(this, g, 0, 0);}
                if (counter >= 20){
                    framesX[20].setImage(framesX[20].getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT));
                    framesX[20].paintIcon(this, g, 0, 0);}
                
                if (counter <21){
                    repaint();
                }
            
                try{
                    Thread.sleep(5);
                }
                catch(InterruptedException e){
                    System.out.println("ThreadSleepError");
                }
                counter++;
            }
        if (ok==2){
            super.paintComponent(g);
                if (counter<31){
                    framesO[counter].setImage(framesO[counter].getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT));
                    framesO[counter].paintIcon(this, g, 0, 0);}
                if (counter >= 30){
                    framesO[30].setImage(framesO[30].getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT));
                    framesO[30].paintIcon(this, g, 0, 0);}
                
                if (counter <31){
                    repaint();
                }
            
                try{
                    Thread.sleep(5);
                }
                catch(InterruptedException e){
                    System.out.println("ThreadSleepError");
                }
                counter++;
        }
        }
    else{
        super.paintComponent(g);
    }
    
    }
}