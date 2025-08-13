package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice choiceEmp;

    JButton remove, back;

    RemoveEmployee(){

        JLabel label = new JLabel("Employee ID");
        label.setBounds(50,50,100,30);
        label.setFont(new Font("san_serif",Font.BOLD,15));
        add(label);

        choiceEmp = new Choice();
        choiceEmp.setBounds(200,50,120,30);
        add(choiceEmp);


        try{

            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from employee");

            while (resultSet.next()){
                choiceEmp.add(resultSet.getString("empID"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel labelName = new JLabel("Name");
        labelName.setBounds(50,100,100,20);
        labelName.setFont(new Font("san_serif",Font.BOLD,15));
        add(labelName);

        JLabel textName = new JLabel();
        textName.setBounds(200,100,100,20);
        textName.setFont(new Font("san_serif",Font.BOLD,15));
        add(textName);

        JLabel labelDesignation = new JLabel("Designation");
        labelDesignation.setBounds(50,150,100,20);
        labelDesignation.setFont(new Font("san_serif",Font.BOLD,15));
        add(labelDesignation);

        JLabel textDesignation = new JLabel();
        textDesignation.setBounds(200,150,200,20);
        textDesignation.setFont(new Font("san_serif",Font.BOLD,15));
        add(textDesignation);

        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(50,200,100,20);
        labelEmail.setFont(new Font("san_serif",Font.BOLD,15));
        add(labelEmail);

        JLabel textEmail = new JLabel();
        textEmail.setBounds(200,200,200,20);
        textEmail.setFont(new Font("san_serif",Font.BOLD,15));
        add(textEmail);

        JLabel labelPhone = new JLabel("Phone");
        labelPhone.setBounds(50,250,100,20);
        labelPhone.setFont(new Font("san_serif",Font.BOLD,15));
        add(labelPhone);

        JLabel textPhone = new JLabel();
        textPhone.setBounds(200,250,100,20);
        textPhone.setFont(new Font("san_serif",Font.BOLD,15));
        add(textPhone);

        back = new JButton("Back");
        back.setBounds(50,350,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        remove = new JButton("Remove");
        remove.setBounds(200,350,100,30);
        remove.setBackground(Color.BLACK);
        remove.setForeground(Color.WHITE);
        remove.addActionListener(this);
        add(remove);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img1 = new JLabel(i3);
        img1.setBounds(700,80,200,200);
        add(img1);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i22 = i11.getImage().getScaledInstance(1120,630,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel img2 = new JLabel(i33);
        img2.setBounds(0,0,1120,630);
        add(img2);


        try{

            conn c = new conn();
            String query = "select * from employee where empID = '"+choiceEmp.getSelectedItem()+"'";
            ResultSet resultSet =  c.statement.executeQuery(query);

            while (resultSet.next()){

                textName.setText(resultSet.getString("name"));
                textDesignation.setText(resultSet.getString("designation"));
                textEmail.setText(resultSet.getString("email"));
                textPhone.setText(resultSet.getString("phone"));

            }

        }catch (Exception e){
            e.printStackTrace();
        }

        choiceEmp.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {

                try{

                    conn c = new conn();
                    String query = "select * from employee where empID = '"+choiceEmp.getSelectedItem()+"'";
                    ResultSet resultSet = c.statement.executeQuery(query);

                    while (resultSet.next()){

                        textName.setText(resultSet.getString("name"));
                        textDesignation.setText(resultSet.getString("designation"));
                        textEmail.setText(resultSet.getString("email"));
                        textPhone.setText(resultSet.getString("phone"));
                    }

                }catch (Exception E){

                    E.printStackTrace();
                }

            }
        });



        setSize(1000,500);
        setLayout(null);
        setLocation(300,150);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == remove){

            try{
                conn c = new conn();
                String query = "delete from employee where empID = '"+choiceEmp.getSelectedItem()+"'";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Employee Removed Successfully");

                new Dashboard();
                setVisible(false);

            }catch (Exception E){
                E.printStackTrace();
            }

        }else{

            new Dashboard();
            setVisible(false);

        }
    }


    public static void main(String[] args) {

        new RemoveEmployee();
    }
}
