package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField tusername;

    JPasswordField tpassword;

    JButton login, back;

    Login(){

        JLabel username = new JLabel("Username");
        username.setBounds(40,60,100,30);
        add(username);

        tusername = new JTextField();
        tusername.setBounds(130,60,200, 30);
        add(tusername);

        JLabel password = new JLabel("Password");
        password.setBounds(40,100,100,30);
        add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(130,100,200,30);
        add(tpassword);

        login = new JButton("Login");
        login.setBounds(130,160,90,30);
        login.addActionListener(this);
        add(login);

        back = new JButton("Back");
        back.setBounds(240,160,90,30);
        back.addActionListener(this);
        add(back);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imgg = new JLabel(i33);
        imgg.setBounds(370,30,600,300);
        add(imgg);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);

        setSize(600,300);
        setLocation(450,200);
        setLayout(null);
        setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == login){

            try{

                String username = tusername.getText();
                String password = tpassword.getText();

                conn conn = new conn();

                String  query = "select * from login where username = '"+ username +"'and password = '"+ password +"'";

                ResultSet resultSet = conn.statement.executeQuery(query);

                if (resultSet.next()){
                    new Dashboard();
                    setVisible(false);
                }
                else{
                    JOptionPane.showMessageDialog(null,"Invalid Credentials....!");
                }


            }catch (Exception E){
                E.printStackTrace();
            }

        }

        else if (e.getSource() == back) {
            System.exit(90);

        }

    }


    public static void main(String[] args) {

        new Login();

    }

}
