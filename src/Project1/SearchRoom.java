
package Project1;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;


public class SearchRoom extends JFrame  implements ActionListener{
    JButton back,submit;
    JTable table;
    JComboBox bedtype;
    JCheckBox available;
SearchRoom(){    
    setBounds(300,200,1000,600);
    setLayout(null);
     getContentPane().setBackground(Color.white);
       
       
      JLabel txt=new JLabel("Search for Room");
      txt.setFont(new Font("Tahoma",Font.PLAIN,20));
      txt.setBounds(400,30,200,30);
      add(txt);
      
       JLabel lblbed=new JLabel("Bed Type");
        lblbed.setBounds(50,100,100,25);
        add(lblbed);
        String options[]={"Single Bed","Double Bed"};
        bedtype =new JComboBox(options);
        bedtype.setBounds(150,100,150,25);
        bedtype.setBackground(Color.white);
        add(bedtype);
        available=new JCheckBox("Only Display Available");
        available.setBounds(650,100,150,25);
        available.setBackground(Color.white);
        add(available);
        
        JLabel l1=new JLabel("Room Number");
        l1.setBounds(50,180,100,20);
        add(l1);
        
        JLabel l2=new JLabel("Availability");
        l2.setBounds(270,180,100,20);
        add(l2);
        JLabel l3=new JLabel(" Cleaning Status");
        l3.setBounds(460,180,100,20);
        add(l3);
        JLabel l4=new JLabel("Price");
        l4.setBounds(660,180,100,20);
        add(l4);
        JLabel l5=new JLabel("Bed Type");
        l5.setBounds(860,180,100,20);
        add(l5);
        table =new JTable();
        table.setBounds(0,230,1000,250);
        add(table);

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
    new SearchRoom();
}

    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==submit){
           try{
               Conn c=new Conn();
               String query="select* from room where TypeofBed='"+bedtype.getSelectedItem()+"'";
               String qeury1="select * from room where available='Available' AND  TypeofBed='"+bedtype.getSelectedItem()+"' ";
               ResultSet rs;
               if(available.isSelected()){
                  rs= c.s.executeQuery(qeury1);
               }
               else{
                   rs=c.s.executeQuery(query);
               }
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
