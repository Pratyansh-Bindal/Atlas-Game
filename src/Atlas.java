import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;
public class Atlas extends JFrame implements ActionListener
{
    ArrayList<Integer> pass=new ArrayList<Integer>();
    ArrayList<Integer> turn=new ArrayList<Integer>();
    ArrayList<String> names=new ArrayList<String>();
    ArrayList<Integer> score=new ArrayList<>();
    int out=0;
    int i;
    char c='S';
    public static final ArrayList<String> COUNTRIES = new ArrayList<>(Arrays.asList(
            "AFGHANISTAN","ALBANIA","ALGERIA","ANDORRA","ANGOLA","ANTIGUA AND BARBUDA",
            "ARGENTINA","ARMENIA","AUSTRALIA","AUSTRIA","AZERBAIJAN",
            "BAHAMAS","BAHRAIN","BANGLADESH","BARBADOS","BELARUS",
            "BELGIUM","BELIZE","BENIN","BHUTAN","BOLIVIA","BOSNIA AND HERZEGOVINA",
            "BOTSWANA","BRAZIL","BRUNEI","BULGARIA","BURKINA FASO","BURUNDI",
            "CABO VERDE","CAMBODIA","CAMEROON","CANADA","CENTRAL AFRICAN REPUBLIC",
            "CHAD","CHILE","CHINA","COLOMBIA","COMOROS","DEMOCRATIC REPUBLIC OF THE CONGO",
            "REPUBLIC OF THE CONGO","COSTA RICA","CROATIA","CUBA","CYPRUS","CZECHIA",
            "DENMARK","DJIBOUTI","DOMINICA","DOMINICAN REPUBLIC","ECUADOR","EGYPT","EL SALVADOR",
            "EQUATORIAL GUINEA","ERITREA","ESTONIA","ESWATINI","ETHIOPIA","FIJI",
            "FINLAND","FRANCE","GABON","GAMBIA","GEORGIA","GERMANY","GHANA",
            "GREECE","GRENADA","GUATEMALA","GUINEA","GUINEA-BISSAU","GUYANA",
            "HAITI","HONDURAS","HUNGARY","ICELAND","INDIA","INDONESIA","IRAN",
            "IRAQ","IRELAND","ISRAEL","ITALY","JAMAICA","JAPAN","JORDAN",
            "KAZAKHSTAN","KENYA","KIRIBATI","KOSOVO","KUWAIT","KYRGYZSTAN",
            "LAOS","LATVIA","LEBANON","LESOTHO","LIBERIA","LIBYA","LIECHTENSTEIN",
            "LITHUANIA","LUXEMBOURG","MADAGASCAR","MALAWI","MALAYSIA","MALDIVES",
            "MALI","MALTA","MARSHALL ISLANDS","MAURITANIA","MAURITIUS","MEXICO",
            "FEDERATED STATES OF MICRONESIA","MOLDOVA","MONACO","MONGOLIA","MONTENEGRO","MOROCCO",
            "MOZAMBIQUE","MYANMAR","NAMIBIA","NAURU","NEPAL","NETHERLANDS",
            "NEW ZEALAND","NICARAGUA","NIGER","NIGERIA","NORTH KOREA",
            "NORTH MACEDONIA","NORWAY","OMAN","PAKISTAN","PALAU","PALESTINE",
            "PANAMA","PAPUA NEW GUINEA","PARAGUAY","PERU","PHILIPPINES","POLAND",
            "PORTUGAL","QATAR","ROMANIA","RUSSIA","RWANDA","SAINT KITTS AND NEVIS",
            "SAINT LUCIA","SAINT VINCENT AND THE GRENADINES","SAMOA","SAN MARINO",
            "SAO TOME AND PRINCIPE","SAUDI ARABIA","SENEGAL","SERBIA","SEYCHELLES",
            "SIERRA LEONE","SINGAPORE","SLOVAKIA","SLOVENIA","SOLOMON ISLANDS",
            "SOMALIA","SOUTH AFRICA","SOUTH KOREA","SOUTH SUDAN","SPAIN",
            "SRI LANKA","SUDAN","SURINAME","SWEDEN","SWITZERLAND","SYRIA",
            "TAIWAN","TAJIKISTAN","TANZANIA","THAILAND","TIMOR-LESTE","TOGO",
            "TONGA","TRINIDAD AND TOBAGO","TUNISIA","TURKEY","TURKMENISTAN",
            "TUVALU","UGANDA","UKRAINE","UNITED ARAB EMIRATES","UNITED KINGDOM",
            "UNITED STATES OF AMERICA","URUGUAY","UZBEKISTAN","VANUATU","VATICAN CITY",
            "VENEZUELA","VIETNAM","YEMEN","ZAMBIA","ZIMBABWE","AFRICA","ASIA","EUROPE","NORTH AMERICA","SOUTH AMERICA","OCEANIA"
    ));
    ArrayList<String> C=new ArrayList<String>();
    int n;
    JLabel l=new JLabel("Welcome to ATLAS");
    JLabel l1=new JLabel("Number of Players:");
    JTextField t1=new JTextField(10);
    JButton b1=new JButton("Submit");
    JButton b2,b3,b4;
    JCheckBox c1=new JCheckBox("We agree to the terms and conditions of the game");
    GridBagConstraints g=new GridBagConstraints();
    Atlas()
    {
        setTitle("Atlas Profile");
        setSize(400,400);
        setLayout(new GridBagLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        l.setFont(new Font("Arial", Font.BOLD, 20));
        g.insets=new Insets(10,10,10,10);
        g.gridx=1;
        g.gridy=0;
        g.gridwidth=2;
        g.anchor=GridBagConstraints.CENTER;
        add(l,g);
        g.gridx=0;
        g.gridy=1;
        g.anchor=GridBagConstraints.WEST;
        add(l1,g);
        g.gridy=1;
        g.gridx=2;
        t1.setToolTipText("Maximum 6 players allowed");
        add(t1,g);
        b1.setSize(60,30);
        g.gridy=2;
        g.gridx=2;
        add(b1,g);
        b1.addActionListener(this);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getActionCommand().equalsIgnoreCase("Quit Game"))
        {
            out=n;
            Winner();
            System.exit(0);
        }
        else if(e.getActionCommand().equalsIgnoreCase("Quit"))
        {
            update();
            play();
        }
        else if(e.getActionCommand().equalsIgnoreCase("SKIP"))
        {
            if(pass.get(i)==0)
            {
                JOptionPane.showMessageDialog(this,"You have already skipped the chance");
                if(turn.get(i)==0)
                {
                    JOptionPane.showMessageDialog(this,"Last pass Had been used before\n YOU ARE OUT!!!");
                    update();
                }
                else
                {
                    if(i==names.size()-1)
                        i=0;
                    else
                        i++;
                }
            }
            else
            {
                pass.set(i,0);
                if(i==names.size()-1)
                    i=0;
                else
                    i++;
            }
            play();
        }
        else if(e.getActionCommand().equalsIgnoreCase("Done"))
        {
            String s=t1.getText();
            t1.setText("");
            if(s.trim().isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Please enter a valid country Name.");
                if(turn.get(i)==0)
                {
                    JOptionPane.showMessageDialog(this,"Last pass Had been used before\n you are out!!!");
                    update();
                }
                else
                    turn.set(i,turn.get(i)-1);
            }
            if(C.contains(s.toUpperCase()))
            {
                JOptionPane.showMessageDialog(this,"Country Already used.");
                if(turn.get(i)==0)
                {
                    JOptionPane.showMessageDialog(this,"Last pass Had been used before\n you are out!!!");
                    update();

                }
                else
                    turn.set(i,turn.get(i)-1);
            }
            else if(Character.toUpperCase(s.charAt(0))!=Character.toUpperCase(c))
            {
                JOptionPane.showMessageDialog(this,"Country First Letter Mismatch");
                if(turn.get(i)==0)
                {
                    JOptionPane.showMessageDialog(this,"Last pass Had been used before\n you are out!!!");
                    update();
                }
                else
                    turn.set(i,turn.get(i)-1);
                return;
            }
            else if(COUNTRIES.contains(s.toUpperCase()))
            {
                C.add(s.toUpperCase());
                c=s.charAt(s.length()-1);
                COUNTRIES.remove(s.toUpperCase());
                score.set(i,score.get(i)+1);
            }
            else
            {
                JOptionPane.showMessageDialog(this,"Invalid Country");
                if(turn.get(i)==0)
                {
                    JOptionPane.showMessageDialog(this,"Last pass Had been used before\n you are out!!!");
                    update();
                }
                else
                    turn.set(i,turn.get(i)-1);
            }
            i++;
            if(i==n-out)
                i=0;
            if(out<n-1)
                play();
            else
            {
                Winner();
                System.exit(0);
            }
            if(out<n-1)
                play();
        }
        else if(e.getActionCommand().equalsIgnoreCase("Submit"))
        {
            n=Integer.parseInt(t1.getText());
            if(t1.getText().isEmpty())
            {
                JOptionPane.showMessageDialog(this,"Please enter the number of players");
                t1.setText("");
                return;
            }
            if(n<2 || n>6)
            {
                JOptionPane.showMessageDialog(this,"Invalid Number of Players");
                t1.setText("");
                return;
            }
            for(int i=0;i<n;i++)
            {
                pass.add(1);
                turn.add(3);
                score.add(0);
            }
            t1.setToolTipText(null);
            newframe();
        }
        else if(e.getActionCommand().equalsIgnoreCase("Enter"))
        {
            for (Component c : getContentPane().getComponents())
            {
                if (c instanceof JTextField)
                {
                    JTextField tf = (JTextField) c;
                    {
                        if(tf.getText().isEmpty())
                        {
                            JOptionPane.showMessageDialog(this,"Please enter the name of the player");
                            return;
                        }
                        else if(names.contains(tf.getText()))
                        {
                            JOptionPane.showMessageDialog(this,"Player Name Already Used");
                            return;
                        }
                        else if(tf.getText().trim().isEmpty())
                        {
                            JOptionPane.showMessageDialog(this,"Player Name Cannot be a Space");
                            return;
                        }
                        names.add(tf.getText());
                        remove(tf);
                    }
                }
            }
            rules();
        }
        else if(e.getActionCommand().equalsIgnoreCase("Start"))
        {
            if(!c1.isSelected())
            {
                JOptionPane.showMessageDialog(this,"Please agree to the terms and conditions of the game");
                return;
            }
            dispose();
            decide();
        }
    }
    void update()
    {
        names.remove(i);
        turn.remove(i);
        pass.remove(i);
        score.remove(i);
        ++out;
        if(names.size()==1)
            Winner();
    }
    void Winner()
    {
        if(out==n-1)
        {
            JOptionPane.showMessageDialog(this,"The winner is: "+names.get(0));
            JOptionPane.showMessageDialog(this,"Game Over!!!");
            return;
        }
        int m=score.get(0);
        int z=0;
        for(int i=0;i<names.size();i++)
        {
            if(m<score.get(i))
            {
                z=i;
                m=score.get(i);
            }
        }
        JOptionPane.showMessageDialog(this,"The winner is: "+names.get(z));
        JOptionPane.showMessageDialog(this,"Game Over!!!");
    }
    void decide()
    {
        getContentPane().removeAll();
        setSize(800,500);
        setLayout(new GridBagLayout());
        setTitle("!!!PLAY THE GAME!!! ENJOY");
        g.gridx=0;
        g.gridy=0;
        g.gridwidth=1;
        g.anchor=GridBagConstraints.CENTER;
        add(l,g);
        l1.setText("Place to guess:");
        g.gridy=1;
        add(l1,g);
        g.gridx=2;
        t1=new JTextField(30);
        t1.setText("");
        add(t1,g);
        g.gridy=2;
        JPanel p=new JPanel();
        p.setLayout(new GridLayout(1,4));
        g.anchor=GridBagConstraints.WEST;
        b1=new JButton("Done");
        b2=new JButton("Skip");
        b2.setToolTipText("You can skip the chance only once.");
        b3=new JButton("Quit");
        b3.setToolTipText("Only the player qutting the game will be marked as out");
        p.add(b1);
        p.add(b2);
        p.add(b3);
        b4=new JButton("Quit Game");
        b4.setToolTipText("All the players will be marked as out declaring the first encountered player to be the winner");
        p.add(b4);
        add(p,g);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        play();
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
    }
    void play()
    {
        l.setText(names.get(i)+"'s Turn:");
        revalidate();
        repaint();
    }
    void rules()
    {
        setTitle("Atlas Rules");
        for (Component c : getContentPane().getComponents())
        {
            if (c instanceof JLabel)
            {
                JLabel ln = (JLabel) c;
                remove(ln);
            }
        }
        setSize(800,500);
        l.setText("Rules of the Game:");
        g.gridx=1;
        g.gridy=0;
        g.gridwidth=2;
        g.anchor=GridBagConstraints.CENTER;
        add(l,g);
        g.gridwidth=5;
        l1.setText("->  You are going to play this game among "+n+" players you have choosen.");
        g.gridy=1;
        g.gridx=0;
        g.anchor=GridBagConstraints.WEST;
        add(l1,g);
        remove(b1);
        g.gridy=2;
        add(new JLabel("-> All players will be allowed to skip the chance only once."),g);
        g.gridy=3;
        add(new JLabel("-> All the players will be allowed to give the wrong or repeated answers thrice only."),g);
        g.gridy=4;
        add(new JLabel("-> Spelling of the Country/Continent should also be correct."),g);
        g.gridy=5;
        add(new JLabel("-> The winner will be the player who is the last one standing."),g);
        g.gridy=6;
        add(new JLabel("-> The players can quit the game at any point of time."),g);
        g.gridy=7;
        add(new JLabel("-> The players should remember the last letter of the previous Country/Continent themselves."),g);
        g.gridy=8;
        add(new JLabel("-> The players starting the game will start the first country with the letter 'S'."),g);
        g.gridy=9;
        add(c1,g);
        c1.setToolTipText("Please agree to the terms and conditions of the game");
        g.gridy=10;
        b1=new JButton("Start");
        g.gridx=3;
        add(b1,g);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        revalidate();
        repaint();
    }
    void newframe()
    {
        l.setText("Player Names:");
        l1.setText("Player 1:");
        remove(b1);
        b1=new JButton("Enter");
        t1.setText("");
        for(int i=2;i<=n;i++)
        {
            g.gridy=i;
            g.gridx=0;
            add(new JLabel("Player "+i+":"),g);
            g.gridx=2;
            add(new JTextField(10),g);
        }
        g.gridy=n+1;
        add(b1,g);
        b1.addActionListener(this);
        revalidate();
        repaint();
    }
    public static void main(String[] args)
    {
        new Atlas();
    }
}