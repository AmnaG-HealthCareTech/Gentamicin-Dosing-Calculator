import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


/////ABW ={Measured weight in kg}}
/// ///Ideal bodyWeight = (males 50kg , females 45 kg + 1 kg per cm over 152 cm)
/// idealBodyWeight = 50 + (height - 152);
/// DDW=IBW+0.4(ABW-IBW)


public class GentamicinDosingCalculator 
{
    public static void main(String[] args) 
    {
        JFrame frame = new JFrame("Gentamicin Dosing Calculator");
        frame.setBounds(0,0,750,600);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon fpic = new ImageIcon("capsule.jpeg");
        Image scaled = fpic.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        JLabel frontScreenPic = new JLabel(new ImageIcon(scaled));
        frontScreenPic.setBounds(270, 20, 50, 50);
        frame.add(frontScreenPic);


        JLabel Heading = new JLabel("Gentamicin Prescribing");
        Heading.setBounds(20,-10, 300,100);
        Heading.setForeground(Color.gray);
        Heading.setFont(new Font("Arial", Font.PLAIN, 24));
        frame.add(Heading);

        JLabel smallHeading = new JLabel("Please fill the fields below");
        smallHeading.setBounds(20,13, 300,100);
        smallHeading.setForeground(Color.black);
        smallHeading.setFont(new Font("Arial", Font.ITALIC, 12));
        frame.add(smallHeading);


        JPanel PatientInformationPanel = new JPanel();
        PatientInformationPanel.setBounds(40,150,300,350);
        PatientInformationPanel.setBackground(Color.white);
        PatientInformationPanel.setLayout(null);
        frame.add(PatientInformationPanel);

        JPanel ResultsPanel = new JPanel();
        ResultsPanel.setBounds(400,150,300,350);
        ResultsPanel.setBackground(Color.white);
        ResultsPanel.setLayout(null);
        frame.add(ResultsPanel);


        JPanel Colored1 = new JPanel();
        Colored1.setBounds(0,0,300,30);
        Colored1.setBackground(Color.gray);
        Colored1.setLayout(null);
        PatientInformationPanel.add(Colored1);

        JLabel PtInfoL = new JLabel("1. Patient Information");
        PtInfoL.setBounds(90,-35, 300,100);
        PtInfoL.setForeground(Color.white);
        PtInfoL.setFont(new Font("Arial", Font.BOLD, 12));
         Colored1.add(PtInfoL);

        JPanel Colored2 = new JPanel();
        Colored2.setBounds(0,0,300,30);
        Colored2.setBackground(Color.gray);
        Colored2.setLayout(null);
        ResultsPanel.add(Colored2);


        JLabel ResultsL = new JLabel("2. Results");
        ResultsL.setBounds(120,-35, 300,100);
        ResultsL.setForeground(Color.white);
        ResultsL.setFont(new Font("Arial", Font.BOLD, 12));
         Colored2.add(ResultsL);


         JLabel HeightL = new JLabel("Height (cm): ");
         HeightL.setBounds(20,13, 300,100);
         HeightL.setForeground(Color.black);
         HeightL.setFont(new Font("Arial", Font.PLAIN, 12));
        PatientInformationPanel.add(HeightL);

        JTextField HeightT = new JTextField();
        HeightT.setBounds(150,45,100,30);
        PatientInformationPanel.add(HeightT);

        HeightT.addKeyListener(new KeyListener()
        {

            
            public void keyPressed(KeyEvent e) 
            {
                
            }

            
            public void keyReleased(KeyEvent e) 
            {
            
            }

            @Override
            public void keyTyped(KeyEvent e) 
            {
                char c = e.getKeyChar();
                if (Character.isLetter(c))
                {
                    e.consume();
                }
                
            }
        });

        JLabel WeightL = new JLabel("Weight (kg): ");
        WeightL.setBounds(20,53, 300,100);
        WeightL.setForeground(Color.black);
        WeightL.setFont(new Font("Arial", Font.PLAIN, 12));
        PatientInformationPanel.add(WeightL);


        JTextField WeightT = new JTextField();
        WeightT.setBounds(150,85,100,30);
        PatientInformationPanel.add(WeightT);

        WeightT.addKeyListener(new KeyListener() {

            
            public void keyPressed(KeyEvent e) 
            {
                
            }

            
            public void keyReleased(KeyEvent e) 
            {
                
            }

          
            public void keyTyped(KeyEvent e) 
            {
                char c = e.getKeyChar();
                if(Character.isLetter(c))
                {
                    e.consume();
                }
                
            }
            
        });


        JLabel AgeL = new JLabel("Age: ");
        AgeL.setBounds(20,93, 300,100);
        AgeL.setForeground(Color.black);
        AgeL.setFont(new Font("Arial", Font.PLAIN, 12));
        PatientInformationPanel.add(AgeL);


        JTextField AgeT = new JTextField();
        AgeT.setBounds(150,125,100,30);
        PatientInformationPanel.add(AgeT);

        AgeT.addKeyListener(new KeyListener() 
        {

            
            public void keyPressed(KeyEvent e) 
            {
                
            }

          
            public void keyReleased(KeyEvent e) 
            {
                
            }

            
            public void keyTyped(KeyEvent e) 
            {
                char c = e.getKeyChar();
                if(Character.isLetter(c))
                {
                    e.consume();
                }
               
            }
            
        });


        JLabel GenderL = new JLabel("Gender (M or F): ");
        GenderL.setBounds(20,133, 300,100);
        GenderL.setForeground(Color.black);
        GenderL.setFont(new Font("Arial", Font.PLAIN, 12));
        PatientInformationPanel.add(GenderL);


        JTextField GenderT = new JTextField();
        GenderT.setBounds(150,165,100,30);
        PatientInformationPanel.add(GenderT);

        GenderT.addKeyListener(new KeyListener() 
        {

           
            public void keyPressed(KeyEvent e) 
            {
                
            }

            
            public void keyReleased(KeyEvent e) 
            {
                
            }

            
            public void keyTyped(KeyEvent e) 
            {
                char c = e.getKeyChar();
                if ( c!='M' && c!= 'F' && c!='m' && c!= 'f' && c != '\b')
                {
                    e.consume();
                }

               if (GenderT.getText().length()>=1 && c != '\b')
               {
                e.consume();
               }

               
                
            }
            
        });



        JLabel CreatL = new JLabel("Creatinine (mmol/L): ");
        CreatL.setBounds(20,183, 300,100);
        CreatL.setForeground(Color.black);
        CreatL.setFont(new Font("Arial", Font.PLAIN, 12));
        PatientInformationPanel.add(CreatL);

        JTextField CreatT = new JTextField();
        CreatT.setBounds(150,215,100,30);
        PatientInformationPanel.add(CreatT);

        CreatT.addKeyListener(new KeyListener() 
        {

            
            public void keyPressed(KeyEvent e)
            {
                
            }

            
            public void keyReleased(KeyEvent e)
            {
                
            }

            
            public void keyTyped(KeyEvent e) 
            {
                char c = e.getKeyChar();
                if(Character.isLetter(c))
                {
                    e.consume();
                }
                
            }
            
        });

       

       JLabel BodyWeightL = new JLabel("Body Weight: ");
       BodyWeightL.setBounds(20,13, 300,100);
       BodyWeightL.setForeground(Color.black);
       BodyWeightL.setFont(new Font("Arial", Font.PLAIN, 12));
       ResultsPanel.add(BodyWeightL);

       JTextField BodyWeightT = new JTextField();
       BodyWeightT.setBounds(170,45,100,30);
       BodyWeightT.setEditable(false);
        ResultsPanel.add(BodyWeightT);


       JLabel IBwL = new JLabel("Ideal Body Weight: ");
       IBwL.setBounds(20,53, 300,100);
       IBwL.setForeground(Color.black);
       IBwL.setFont(new Font("Arial", Font.PLAIN, 12));
       ResultsPanel.add(IBwL);


       JTextField IBwT = new JTextField();
       IBwT.setBounds(170,85,100,30);
       IBwT.setEditable(false);
        ResultsPanel.add(IBwT);


        JLabel DoseDetermeningWeightL = new JLabel("Dose Determining Weight: ");
        DoseDetermeningWeightL.setBounds(20,93, 300,100);
        DoseDetermeningWeightL.setForeground(Color.black);
        DoseDetermeningWeightL.setFont(new Font("Arial", Font.PLAIN, 12));
        ResultsPanel.add(DoseDetermeningWeightL);


        JTextField DoseDetermeningWeightT = new JTextField();
        DoseDetermeningWeightT.setBounds(170,125,100,30);
        DoseDetermeningWeightT.setEditable(false);
        ResultsPanel.add(DoseDetermeningWeightT);


        JLabel CreatClearanceL = new JLabel("Creatinine Clearance: ");
        CreatClearanceL.setBounds(20,133, 300,100);
        CreatClearanceL.setForeground(Color.black);
        CreatClearanceL.setFont(new Font("Arial", Font.PLAIN, 12));
        ResultsPanel.add(CreatClearanceL);


        JTextField CreatClearanceT = new JTextField();
        CreatClearanceT.setBounds(170,165,100,30);
        CreatClearanceT.setEditable(false);
        ResultsPanel.add(CreatClearanceT);


        JLabel GentamicinDoseL = new JLabel("Gentamicin Dose: ");
        GentamicinDoseL.setBounds(20,183, 300,100);
        GentamicinDoseL.setForeground(Color.black);
        GentamicinDoseL.setFont(new Font("Arial", Font.PLAIN, 12));
        ResultsPanel.add(GentamicinDoseL);


        JTextField GentamicinDoseT = new JTextField();
        GentamicinDoseT.setBounds(170,215,100,30);
        GentamicinDoseT.setEditable(false);
        ResultsPanel.add(GentamicinDoseT);



        JButton Calculate  = new JButton("Calculate");
        Calculate.setBounds(90, 273, 100,30);
       PatientInformationPanel.add(Calculate);

       Calculate.addActionListener(new ActionListener() 
       {
        public void actionPerformed(ActionEvent e)
        {
            try 
            {
            System.out.println("Pressed");

            Double patientHeight = Double.parseDouble(HeightT.getText());
            Double patientWeight = Double.parseDouble(WeightT.getText());
            Double patientAge = Double.parseDouble(AgeT.getText());
            Double patientCreat = Double.parseDouble(CreatT.getText());
            String patientGender = GenderT.getText();
            Double ibw;
            Double N;
            Double CrCl;
            Double DDW;
            Double GentaDose;
           
            if(!patientGender.equals("M") && !patientGender.equals("F"))

                {
                    JOptionPane.showMessageDialog(null, "Please enter M or F");
                    return;
                }

                if( patientCreat<=0)
                {
                    JOptionPane.showMessageDialog(null, "Creatinine must be more than 0");
                
                    return ;
                }


            if(patientGender.equals("M"))
                {
                    ibw = 50 + (patientHeight-152)  ; 
                    N=1.23;
                }
                else  
                {
                    ibw = 45 + (patientHeight-152);
                    N=1.04;

                }


                if(patientWeight>(1.2*ibw))
                    {
                        CrCl = (N *(140-patientAge)*ibw / patientCreat);
                        DDW=ibw+ (0.4*(patientWeight-ibw));
                        
                    }
                    else
                    {
    
                        CrCl = (N *(140-patientAge)*patientWeight / patientCreat);
                        DDW = patientWeight;
    
                    }
                    if (CrCl >= 31)
                        {
                            GentaDose = Math.min(DDW * 5, 480);
                        }
                        else
                        {
                            GentaDose = Math.min(DDW * 3, 240);
                        }
                        
                        GentaDose = Math.floor(GentaDose / 20) * 20;
                        


                       


                    

                    
                    CrCl = Math.round (CrCl*100.0)/100.0;
                    CreatClearanceT.setText(""+ CrCl );
                    BodyWeightT.setText(""+patientWeight);
                    IBwT.setText(""+ibw);
                    DoseDetermeningWeightT.setText(""+DDW);
                    GentamicinDoseT.setText(""+ GentaDose);
                    

                    
            


             

        }

        catch (NumberFormatException ex)
        {
            JOptionPane.showMessageDialog(null, "Please enter valid number");
        }
        
       }});







        frame.setVisible(true);
        
    }
    
}
