import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.concurrent.atomic.AtomicInteger;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Arrays;
class App1{
  private static int[] dimArray = new int[9];
  public static int[][] movesInArray;
  public static int[][] movesInArrayCopy;
  static AtomicInteger buttonCheck;
  static boolean winMove = false;
  static int counter;
  static int assignedNumber;
  static AtomicInteger turnCounter;
  static AtomicInteger row;
  static AtomicInteger column;
  static AtomicInteger oddEven;
  static int buttonNumInternational;
  static boolean clear;
  private static Thing1[] buttons;
    public static void main(String[] args){
        System.setProperty("sun.java2d.uiScale", "1.0");
        buttons = new Thing1[9];
        movesInArray = new int[3][3];
        buttonCheck = new AtomicInteger(0);
        turnCounter = new AtomicInteger(0);
        UIManager.getDefaults().put("Button.disabledText",Color.BLACK);
        JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.setSize(new Dimension(600,600));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(400,400));       
        JPanel mainPanel = new JPanel();
        JPanel gridFrame = new JPanel(new GridBagLayout());
        gridFrame.setPreferredSize(frame.getSize());
        mainPanel.setLayout(new GridLayout(3,3));
        mainPanel.setPreferredSize(new Dimension(700,700));
        gridFrame.add(mainPanel);
        frame.add(gridFrame);
        
        AtomicInteger windowWidth = new AtomicInteger(0);
        AtomicInteger windowHeight = new AtomicInteger(0);
        row = new AtomicInteger(0);
        column =  new AtomicInteger(0);
        frame.addComponentListener(new ComponentAdapter() {
          public void componentResized(ComponentEvent componentEvent) {
           windowWidth.set((int) frame.getBounds().getWidth());
           windowHeight.set((int) frame.getBounds().getHeight());
           if (windowHeight.intValue()<800){
            mainPanel.setPreferredSize(new Dimension(700, windowHeight.intValue()-100));
            SwingUtilities.updateComponentTreeUI(mainPanel);
            
           } 
           if (windowWidth.intValue()<800&&windowHeight.intValue()<800){
            mainPanel.setPreferredSize(new Dimension(windowWidth.intValue()-100,windowHeight.intValue()-100));
            SwingUtilities.updateComponentTreeUI(mainPanel);
           }
            else if (windowWidth.intValue()<800) {
             
            mainPanel.setPreferredSize(new Dimension(windowWidth.intValue()-100,700));
            SwingUtilities.updateComponentTreeUI(mainPanel); } 
           if (windowWidth.intValue()>800&&windowHeight.intValue()>800){
            mainPanel.setPreferredSize(new Dimension(700,700));
            SwingUtilities.updateComponentTreeUI(mainPanel); 
           }
  
           }
          
      });
        
        for (int i = 0;i<9;i++) {
           final int buttonNum = i;
           String stringButtonNum = String.valueOf(i);
           buttons[buttonNum] = new Thing1();
           buttons[buttonNum].initialization();
           mainPanel.add(buttons[buttonNum]);
           buttons[buttonNum].setBackground(Color.WHITE);
           buttons[buttonNum].setContentAreaFilled( false );
           buttons[buttonNum].setFocusPainted(false);
           buttons[buttonNum].setBorder(BorderFactory.createLineBorder(Color.black,3));
           buttons[buttonNum].addActionListener(new ActionListener(){
            @Override
           public void actionPerformed(ActionEvent ae) {
           if (turnCounter.intValue()%2==0){
            buttons[buttonNum].getvalues(1);
            buttons[buttonNum].setEnabled(false);
            buttonNumInternational = buttonNum;
            turnCounter.incrementAndGet();
            registerMove();
            computerMove();
            winDetect(movesInArray);
            
           } 
           else{
            assignedNumber=buttonNum;
            buttons[buttonNum].getvalues(2);       
            buttonNumInternational = buttonNum;
            turnCounter.incrementAndGet();
            buttons[buttonNum].setEnabled(false);
            registerMove();
            winDetect(movesInArray);
            
           }
        }
      });            
      }
    }
    public static void computerMove(){
        for (int yAxis = 0; yAxis<3; yAxis++){
            for (int xAxis = 0; xAxis < 3; xAxis++){
                //Resets by the declaring of the new value
                movesInArrayCopy = Arrays.copyOf(movesInArray, 9);
                if (movesInArrayCopy[yAxis][xAxis]==0){
                  movesInArrayCopy[yAxis][xAxis] = 2;
                  winDetect(movesInArrayCopy);
                  if (winMove==true){
                    System.out.println("MAO");
                    winMove=false;
                    turnCounter.incrementAndGet();
                    movesInArray[yAxis][xAxis] = 1;
                    winDetect(movesInArray);
                    int toNumber = (yAxis*3)+xAxis;
                    buttons[toNumber].getvalues(2);
                    buttons[toNumber].clear(1);
                    buttons[toNumber].repaint();
                    buttons[toNumber].setEnabled(false);
                    
                  }else{
                    movesInArrayCopy[yAxis][xAxis] = 0;
                  }
                  
                }
               
                System.out.println(Arrays.deepToString(movesInArray));
            }
        }
    }
    public static void clear(){
      buttonCheck.set(0);
      turnCounter.set(0);
      for (int k = 0; k<9; k++){
      buttons[k].getvalues(0);
      }
      for (int b =0, qo= 0, bo=0,dk=0; b<9; b++, dk++,qo++){
        if (dk==3) {
        dk=0;
        bo++;
        qo=0;
      }
      buttons[b].setEnabled(true);
      if (bo<3 && qo<3){
      movesInArray[bo][qo] = 0;
      turnCounter.set(0);           
      }
      }; 
      
     
    }
    public static void registerMove(){
            System.out.println(buttonNumInternational);
            row.set(buttonNumInternational/3);  
            column.set((buttonNumInternational+1));
            if (column.intValue()%3==0){
              if (column.intValue()==0) {
                column.set(0);
              }
              else {
                column.set(2);   
              }
            }
            else{
              if (column.decrementAndGet()%3==0) {
                column.set(0);
              } else{
                column.set(1);
              }
            }
            
           
            if (turnCounter.intValue()%2==0){
            movesInArray[row.intValue()][column.intValue()]=1;
            }
            else {
            movesInArray[row.intValue()][column.intValue()]=2;
            }
            System.out.println(Arrays.deepToString(movesInArray)); 
            winDetect(movesInArray);
      }
      public static void winDetect(int[][] passedArray){
      for (int n=1; n<3;n++){
       for (int u=0, p=1, k=0, d=0,q=0,b=0,m=0; u<9;p++,u++,q++){
          if (passedArray[k][q]==n) {
              d+=1;
              if (d==3) {
                System.out.println("Horizontal win!"+n);
                if (Arrays.equals(passedArray, movesInArray)){
                  clear();
                }
                else{
                  winMove = true;
                }
                }}
          if (passedArray[q][k]==n) {
                b+=1;
                if (b==3) {
                  System.out.println("Vertical Win!"+n);
                  if (Arrays.equals(passedArray, movesInArray)){
                    clear();
                }
                else{
                  winMove = true;
                }}}
          if (passedArray[q][q]==n) {
            m+=1;
            if (m==3){
              System.out.print("diagonal win!"+n);
              if (Arrays.equals(passedArray, movesInArray)){
                clear();
            }
            else{
              winMove = true;
            }
            }}
          if (passedArray[0][2] ==n && passedArray[1][1] ==n && passedArray[2][0] ==n){
            System.out.println("Diagonal Win!"+n);
            if (Arrays.equals(passedArray, movesInArray)){
              clear();
          }
          else{
            winMove = true;
          }
                System.out.println("j");
            
          }
              if (p%3==0){
              q=-1;
              k+=1;
              d=0;
              m=0;
              b=0;
         
        }
       }
        if (turnCounter.intValue()== 9) {
                clear();
        }
      }
    }
 }
          