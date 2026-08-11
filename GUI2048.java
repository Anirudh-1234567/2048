import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.util.Random ;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.awt.event.KeyAdapter ;
import java.awt.event.KeyEvent;
class GUI2048{
    public static void main(String[] args) {
        Board b = new Board();
        b.initialise();
    }
}
class Backend{
    int a, temp,score=0;
    Board bo ;
    int grid[][] = new int[4][4] ,  grid1[][] = new int[4][4];
    Random r = new Random();
    Backend(Board b){
        bo=b;
        int i,j ;
        for(i=0;i<4;i++)
            for(j=0;j<4;j++)
                grid[i][j]=0;
        temp = r.nextInt(16) ;
        grid[temp/4][temp%4]=r.nextInt(10)<9 ? 2 : 4 ;
        do{
            temp=r.nextInt(16);
            if(grid[temp/4][temp%4]!=0) continue ;
            else{
                grid[temp/4][temp%4]=r.nextInt(10)<9 ? 2 : 4 ;
                break;
            }
        }while(true);
    }
    void move (char in){
        int i,j ,k,temp=0;
        switch (in){
            case 'a' : case 'A' :
            for(i=0;i<4;i++)
                for(k=0;k<3;k++){
                    for(j=0;j<3;j++){
                        if(grid[i][j]==0&&grid[i][j+1]!=0){
                            grid[i][j]=grid[i][j+1];
                            grid[i][j+1]=0;
                            continue;
                        }
                    }
                }
            for(i=0;i<4;i++)
                for(k=0;k<3;k++){
                    for(j=0;j<3;j++){
                        if(grid[i][j]==grid[i][j+1]){
                            grid[i][j]+=grid[i][j+1];
                            grid[i][j+1]=0;
                            score+=grid[i][j];
                            k+=1;
                        }
                    }
                }
            for(i=0;i<4;i++)
                for(k=0;k<3;k++){
                    for(j=0;j<3;j++){
                        if(grid[i][j]==0&&grid[i][j+1]!=0){
                            grid[i][j]=grid[i][j+1];
                            grid[i][j+1]=0;
                            continue;
                        }
                    }
                }                                
            break;
            case 'w' : case 'W' :
            for(j=0;j<4;j++)
                for(k=0;k<3;k++){
                    for(i=0;i<3;i++){
                        if(grid[i][j]==0&&grid[i+1][j]!=0){
                            grid[i][j]=grid[i+1][j];
                            grid[i+1][j]=0;
                            continue;
                        }
                    }
                }
            for(j=0;j<4;j++)                
                for(k=0;k<3;k++){
                    for(i=0;i<3;i++){
                        if(grid[i][j]==grid[i+1][j]){
                            grid[i][j]+=grid[i+1][j];
                            grid[i+1][j]=0;
                            score+=grid[i][j];
                            k+=1;
                        }
                    }
                }           
            for(j=0;j<4;j++)                     
                for(k=0;k<3;k++){
                    for(i=0;i<3;i++){
                        if(grid[i][j]==0&&grid[i+1][j]!=0){
                            grid[i][j]=grid[i+1][j];
                            grid[i+1][j]=0;
                            continue;
                        }
                    }
                }                
            break;
            case 's' : case 'S' :
            for(j=0;j<4;j++)
                for(k=0;k<3;k++){
                    for(i=3;i>=1;i--){
                        if(grid[i][j]==0&&grid[i-1][j]!=0){
                            grid[i][j]=grid[i-1][j];
                            grid[i-1][j]=0;
                            continue;
                        }
                    }
                }
            for(j=0;j<4;j++)
                for(k=0;k<3;k++){
                    for(i=3;i>=1;i--){
                        if(grid[i][j]==grid[i-1][j]){
                            grid[i][j]+=grid[i-1][j];
                            grid[i-1][j]=0;
                            score+=grid[i][j];
                            k+=1;
                        }
                    }
                }
            for(j=0;j<4;j++)
                for(k=0;k<3;k++){
                    for(i=3;i>=1;i--){
                        if(grid[i][j]==0&&grid[i-1][j]!=0){
                            grid[i][j]=grid[i-1][j];
                            grid[i-1][j]=0;
                            continue;
                        }
                    }
                }                                
            break;
            case 'd' : case 'D' :
            for(i=0;i<4;i++)
                for(k=0;k<3;k++){
                    for(j=3;j>=1;j--){
                        if(grid[i][j]==0&&grid[i][j-1]!=0){
                            grid[i][j]=grid[i][j-1];
                            grid[i][j-1]=0;
                            continue;
                        }
                    }
                }
            for(i=0;i<4;i++)
                for(k=0;k<3;k++){
                    for(j=3;j>=1;j--){
                        if(grid[i][j]==grid[i][j-1]){
                            grid[i][j]+=grid[i][j-1];
                            grid[i][j-1]=0;
                            score+=grid[i][j];
                            k+=1;
                        }
                    }
                }
            for(i=0;i<4;i++)                
                for(k=0;k<3;k++){
                    for(j=3;j>=1;j--){
                        if(grid[i][j]==0&&grid[i][j-1]!=0){
                            grid[i][j]=grid[i][j-1];
                            grid[i][j-1]=0;
                            continue;
                        }
                    }
                }
            break;
        }
        this.generate();
        this.set();
        for(i=0;i<4;i++)
            for(j=0;j<4;j++)
                grid1[i][j]=grid[i][j];
        this.check();
    }
    void set(){
        int i , j ;
        String l ="";
        for(i=0;i<4;i++)
            for(j=0;j<4;j++){
                    l = grid[i][j]+".png";
                    bo.grid[j][i].setIcon(new ImageIcon(l));
            }
        bo.score2.setText(score+"");
    }
    void check(){
        int i,j ,k,temp=0;
        for(i=0;i<4;i++)
            for(j=0;j<4;j++)
                if(grid[i][j]==2048){
                    Board b = new Board();
                    bo.dispose();
                    b.gameover(1);
                }
        for(i=0;i<4;i++)
            for(k=0;k<3;k++){
                for(j=0;j<3;j++){
                    if(grid1[i][j]==0&&grid1[i][j+1]!=0){
                        grid1[i][j]=grid1[i][j+1];
                        grid1[i][j+1]=0;
                        temp++;
                        continue;
                    }
                }
            }
        for(i=0;i<4;i++)
            for(k=0;k<3;k++){
                for(j=0;j<3;j++){
                    if(grid1[i][j]==grid1[i][j+1]){
                        grid1[i][j]+=grid1[i][j+1];
                        grid1[i][j+1]=0;
                        temp++;
                        k+=1;
                    }
                }
            }
        for(i=0;i<4;i++)
            for(k=0;k<3;k++){
                for(j=0;j<3;j++){
                    if(grid1[i][j]==0&&grid1[i][j+1]!=0){
                        grid1[i][j]=grid1[i][j+1];
                        grid1[i][j+1]=0;
                        temp++;
                        continue;
                    }
                }
            }                                
        for(j=0;j<4;j++)
            for(k=0;k<3;k++){
                for(i=0;i<3;i++){
                    if(grid1[i][j]==0&&grid1[i+1][j]!=0){
                        grid1[i][j]=grid1[i+1][j];
                        grid1[i+1][j]=0;
                        temp++;
                        continue;
                    }
                }
            }
        for(j=0;j<4;j++)                
            for(k=0;k<3;k++){
                for(i=0;i<3;i++){
                    if(grid1[i][j]==grid1[i+1][j]){
                        grid1[i][j]+=grid1[i+1][j];
                        grid1[i+1][j]=0;
                        k+=1;
                        temp++;
                    }
                }
            }           
        for(j=0;j<4;j++)                     
            for(k=0;k<3;k++){
                for(i=0;i<3;i++){
                    if(grid1[i][j]==0&&grid1[i+1][j]!=0){
                        grid1[i][j]=grid1[i+1][j];
                        grid1[i+1][j]=0;
                        temp++;
                        continue;
 
                    }
                }
            }                
        for(j=0;j<4;j++)
            for(k=0;k<3;k++){
                for(i=3;i>=1;i--){
                    if(grid1[i][j]==0&&grid1[i-1][j]!=0){
                        grid1[i][j]=grid1[i-1][j];
                        grid1[i-1][j]=0;
                        temp++;
                        continue;
                    }
                }
            }
        for(j=0;j<4;j++)
            for(k=0;k<3;k++){
                for(i=3;i>=1;i--){
                    if(grid1[i][j]==grid1[i-1][j]){
                        grid1[i][j]+=grid1[i-1][j];
                        grid1[i-1][j]=0;
                        k+=1;
                        temp++;
                    }
                }
            }
        for(j=0;j<4;j++)
            for(k=0;k<3;k++){
                for(i=3;i>=1;i--){
                    if(grid1[i][j]==0&&grid1[i-1][j]!=0){
                        grid1[i][j]=grid1[i-1][j];
                        grid1[i-1][j]=0;
                        temp++;
                        continue;
                    }
                }
            }                                
        for(i=0;i<4;i++)
            for(k=0;k<3;k++){
                for(j=3;j>=1;j--){
                    if(grid1[i][j]==0&&grid1[i][j-1]!=0){
                        grid1[i][j]=grid1[i][j-1];
                        grid1[i][j-1]=0;
                        temp++;
                        continue;
                    }
                }
            }
        for(i=0;i<4;i++)
            for(k=0;k<3;k++){
                for(j=3;j>=1;j--){
                    if(grid1[i][j]==grid1[i][j-1]){
                        grid1[i][j]+=grid1[i][j-1];
                        grid1[i][j-1]=0;
                        temp++;
                        k+=1;
                    }
                }
            }
        for(i=0;i<4;i++)                
            for(k=0;k<3;k++){
                for(j=3;j>=1;j--){
                    if(grid1[i][j]==0&&grid1[i][j-1]!=0){
                        grid1[i][j]=grid1[i][j-1];
                        grid1[i][j-1]=0;
                        temp++;
                        continue;
                    }
                }
            }
        if(temp==0){
            Board game = new Board();
            bo.dispose();
            game.gameover(0);
        }

    }
    void generate(){
        temp=0;
        int i , j ;
        for(i=0;i<4;i++)
            for(j=0;j<4;j++)
               if(grid[i][j]!=0) temp++;
        if (temp==16 ) return ;
        do{
            temp = r.nextInt(16) ;
            if(grid[temp/4][temp%4]!=0) continue;
            grid[temp/4][temp%4]=r.nextInt(10)<9 ? 2 : 4 ;
            break;
        }while(true);
    }
}
class Board extends JFrame implements ActionListener{
    JLabel[][] grid = new JLabel[4][4] ;
    JLabel score1 ,score2;
    Backend back = new Backend(this);
    JButton retry , quit ;
    void initialise(){
        setLayout(null);
        setSize(480,625);
        setDefaultCloseOperation(3);
        JPanel panel = new JPanel();
        score1 = new JLabel("Score :") ;
        score2 = new JLabel("0") ;
        score1.setBounds(0, 480 , 360, 120);
        score2.setBounds(360, 480 , 120, 120);      
        score1.setHorizontalTextPosition(JLabel.CENTER);  
        score1.setVerticalTextPosition(JLabel.CENTER);    
        score1.setFont(new Font("Times New Roman", Font.PLAIN, 100));
        score1.setForeground(new Color(255, 255, 255));
        score1.setBackground(new Color(0, 0, 0));
        score1.setOpaque(true);
        score2.setHorizontalTextPosition(JLabel.CENTER);  
        score2.setVerticalTextPosition(JLabel.CENTER);                  
        score2.setVerticalTextPosition(JLabel.CENTER);    
        score2.setFont(new Font("Times New Roman", Font.PLAIN, 50));
        score2.setForeground(new Color(255, 255, 255));
        score2.setBackground(new Color(0, 0, 0));
        score2.setOpaque(true);
        panel.setPreferredSize(new Dimension(480, 505));
        this.add(score1);
        this.add(score2);        
        int i,j ;
        this.addKeyListener(new MYKeyAdapter());
        for(i=0;i<4;i++){
            for(j=0;j<4;j++){
                grid[i][j] = new JLabel();
                this.add(grid[i][j]);
                grid[i][j].setBounds(120*i, 120*j, 120, 120);
                grid[i][j].setText(null);
                grid[i][j].setIcon(new ImageIcon("0.png"));
            }
        }
        this.add(panel);
        back.set();
        setVisible(true);
    }
    void gameover(int a){
		setLayout(null);
		setSize(450, 625);
		setDefaultCloseOperation(3);
		JLabel l = new JLabel();
		l.setSize(450, 450);
		l.setLocation(0, 0);
		l.setIcon(new ImageIcon(a==0 ? "Lose.png" : "Win.png"));
		retry = new JButton();
		quit = new JButton();
		retry.setBounds(0, 450, 450, 75);
		quit.setBounds(0, 525, 450, 75);
		retry.addActionListener(this);
		quit.addActionListener(this);
		retry.setText("Try Again");
		quit.setText("Quit");
		this.add(l);
		this.add(retry);
		this.add(quit);
		setVisible(true);
    }
    public void actionPerformed(ActionEvent e ){
        if(e.getSource()==retry){
            Board b = new Board();
            this.dispose();
            b.initialise();
        }
        if(e.getSource()==quit){
            this.dispose();
        }

    }
    public class MYKeyAdapter extends KeyAdapter{
        public void keyPressed(KeyEvent e){
            switch (e.getKeyCode()){
                case KeyEvent.VK_LEFT :
                    back.move('a');
                    System.out.print("a");
                break;
                case KeyEvent.VK_RIGHT :
                    back.move('d');
                break;
                case KeyEvent.VK_UP :
                    back.move('w');
                break;
                case KeyEvent.VK_DOWN :
                    back.move('s');
                break;
            }
        }
    }
}
