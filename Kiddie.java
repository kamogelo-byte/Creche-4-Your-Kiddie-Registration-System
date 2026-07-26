package ac.za.creche;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;


public class Kiddie extends JFrame{

    private JTextField txtName;
    private JRadioButton femaleBut;
    private JRadioButton maleBut;
    private JButton btnRegister;
    private JButton btnDisplay;
    private JTextArea txtArea;
    private JScrollPane pane;
    private JLabel gender;
    private ButtonGroup genderGroup;
    ArrayList<String> names = new ArrayList<>();
    ArrayList<String> genders = new ArrayList<>();
    
    public Kiddie() {
        
        //Main Frame
        setTitle("CRECHE 4 YOUR KIDDIE");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Row 1
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Name: ");
        txtName = new JTextField(20);
        
        JPanel panelName = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelName.add(label);
        panelName.add(txtName);
        
        //Row 2
        gender = new JLabel("Gender: ");
        maleBut = new JRadioButton("Male");
        femaleBut = new JRadioButton("Female");
        
        
        genderGroup = new ButtonGroup();
        genderGroup.add(maleBut);
        genderGroup.add(femaleBut);
        
        JPanel genderLabel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderLabel.add(gender);
        genderLabel.add(maleBut);
        genderLabel.add(femaleBut);
        
        //Row3
        btnRegister = new JButton("Register Kiddie");
        btnRegister.addActionListener(new RegisterKiddie());
        
        btnDisplay = new JButton("Display Kiddies");
        btnDisplay.addActionListener(new DisplayKiddies());
        
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        pnlButtons.add(btnRegister);
        pnlButtons.add(btnDisplay);
        
        GridLayout grid = new GridLayout(2, 1);
        JPanel jp = new JPanel();
        jp.setLayout(grid);
        
        jp.add(genderLabel);
        jp.add(pnlButtons);
        
        
        //ROW 4
        txtArea = new JTextArea(8, 30);
        pane = new JScrollPane(txtArea);
        pane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        pane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        
        
        panel.add(panelName, BorderLayout.NORTH);
        panel.add(jp, BorderLayout.WEST);
        panel.add(pane, BorderLayout.SOUTH);
        
        add(panel);
        setVisible(true);
    }
    
    private class RegisterKiddie implements ActionListener{
        
        @Override
        public void actionPerformed(ActionEvent e) {
            
            String name = txtName.getText();
            boolean isMale = maleBut.isSelected();
            boolean isFemale = femaleBut.isSelected();
        
           if((!name.isEmpty()) && (isMale)){
               names.add(name);
               genders.add("Male");
               
               JOptionPane.showMessageDialog(rootPane, "Kiddie registered successfully.");
           }
           else if((!name.isEmpty()) && (isFemale)){
               names.add(name);
               genders.add("Female");
               JOptionPane.showMessageDialog(rootPane, "Kiddie registered successfully.");
           }
           else{
               JOptionPane.showMessageDialog(rootPane, "Please make sure the name is not empty and the Gender is chosen");
           }
           
           txtName.setText("");
           genderGroup.clearSelection();
           txtName.requestFocus();
        }
        
        
    }
    private class DisplayKiddies implements ActionListener{
        
        @Override
        public void actionPerformed(ActionEvent e) {
           
            if(names.isEmpty()){
                txtArea.append("No kiddies are registered");
            }
            else{
                txtArea.append("==========================================\n\tRegistered Kiddies\n==========================================\n");
                for (int i = 0; i < names.size(); i++) {
                    txtArea.append("Name: " + names.get(i) + " Gender: " + genders.get(i) + "\n");
                }
            }
        }
        
        
    }
    public static void main(String[] args){
        Kiddie kiddie = new Kiddie();
    }
}