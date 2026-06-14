
package Project1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;


public class CustomerInfo extends JFrame  implements ActionListener{
    JButton back;
    JTable table;
CustomerInfo(){    
    setBounds(300,200,1000,600);
    setLayout(null);
     getContentPane().setBackground(Color.white);
       
       
  
        
        JLabel l1=new JLabel("Document Type");
        l1.setBounds(40,10,100,20);
        add(l1);
        
        JLabel l2=new JLabel("Number");
        l2.setBounds(170,10,100,20);
        add(l2);
        JLabel l3=new JLabel("Name");
        l3.setBounds(290,10,100,20);
        add(l3);
        JLabel l4=new JLabel("Gender");
        l4.setBounds(400,10,100,20);
        add(l4);
        JLabel l5=new JLabel("Country");
        l5.setBounds(540,10,100,20);
        add(l5);
        JLabel l6=new JLabel("Room No");
        l6.setBounds(660,10,100,20);
        add(l6);
        JLabel l7=new JLabel(" checking Time");
        l7.setBounds(770,10,100,20);
        add(l7);
        JLabel l8=new JLabel("Deposit");
        l8.setBounds(900,10,100,20);
        add(l8);
        table =new JTable();
        table.setBounds(0,40,1000,400);
        add(table);
        try{
            Conn c=new Conn();
            String query="select * from customer";
            ResultSet rs=c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));

           
        }
        catch(Exception e){
        e.printStackTrace();
            
        }
        
        back=new JButton("Back");
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        back.setBounds(420,500,120,30);
        back.addActionListener(this);
        add(back);
        
        
        
       setVisible(true);
    
}

public static void main(String[]args){
    new CustomerInfo();
}

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Reception();
        
        
    }
}

