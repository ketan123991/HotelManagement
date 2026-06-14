
package Project1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;


public class PickUp extends JFrame  implements ActionListener{
    JButton back,submit;
    JTable table;
    Choice typecar;
    JCheckBox available;
PickUp(){    
    setBounds(300,200,1000,600);
    setLayout(null);
     getContentPane().setBackground(Color.white);
       
       
      JLabel txt=new JLabel("Pick Services");
      txt.setFont(new Font("Tahoma",Font.PLAIN,20));
      txt.setBounds(400,30,200,30);
      add(txt);
      
       JLabel lblbed=new JLabel(" Type Of Car");
        lblbed.setBounds(50,100,100,25);
        add(lblbed);
      typecar =new Choice();
      typecar.setBounds(200,100,200,20);
      add(typecar);
      try{
          Conn c=new Conn();
          String query="select *from driver ";
          ResultSet rs=c.s.executeQuery(query);
          while(rs.next()){
              typecar.add(rs.getString("brand"));
          }
      }
      catch(Exception e){
          e.printStackTrace();
      }
       JLabel l1=new JLabel("Name");
        l1.setBounds(50,180,100,20);
        add(l1);
        
        JLabel l2=new JLabel("Age");
        l2.setBounds(200,180,100,20);
        add(l2);
        JLabel l3=new JLabel(" Gender");
        l3.setBounds(330,180,100,20);
        add(l3);
        JLabel l4=new JLabel("Car Company");
        l4.setBounds(460,180,100,20);
        add(l4);
        JLabel l5=new JLabel("Car Model");
        l5.setBounds(600,180,100,20);
        add(l5);
         JLabel l6=new JLabel("Available");
        l6.setBounds(750,180,100,20);
        add(l6);
         JLabel l7=new JLabel("Location");
        l7.setBounds(900,180,100,20);
        add(l7);
        table =new JTable();
        table.setBounds(0,230,1000,250);
        add(table);
        try{
            Conn c=new Conn();
            String query="select * from driver";
            ResultSet rs=c.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }
        catch(Exception q){
            q.printStackTrace();
            
        }

         submit=new JButton("Submit");
        submit.setForeground(Color.white);
        submit.setBackground(Color.BLACK);
        submit.setBounds(250,500,120,25);
        submit.addActionListener(this);
        add(submit);
        
        back=new JButton("Back");
        back.setForeground(Color.white);
        back.setBackground(Color.BLACK);
        back.setBounds(550,500,120,25);
        back.addActionListener(this);
        add(back);
        
        
        
       setVisible(true);
    
}

public static void main(String[]args){
    new PickUp();
}

    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==submit){
           try{
               Conn c=new Conn();
               String query="select * from  driver where brand='"+typecar.getSelectedItem()+"'";
            
               ResultSet rs= c.s.executeQuery(query);;
               
               table.setModel(DbUtils.resultSetToTableModel(rs));
       }
           catch(Exception q){
               q.printStackTrace();
           }
       }
       else if(e.getSource()==back){
           setVisible(false);
           new Reception();
       }
           
        
    }
}
