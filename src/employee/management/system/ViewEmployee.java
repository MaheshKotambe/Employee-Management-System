package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.ResultSet;

public class ViewEmployee extends JFrame implements ActionListener {

    JTable table;

    Choice choiceEmp;

    JButton searchbtn, printbtn, updatebtn, backbtn;

    ViewEmployee(){

        getContentPane().setBackground(Color.LIGHT_GRAY);

        JLabel search = new JLabel("Search by Employee ID");
        search.setBounds(20,20,150,20);
        add(search);

        choiceEmp = new Choice();
        choiceEmp.setBounds(180,20,150,20);
        //choiceEmp.setBackground(Color.WHITE);
        choiceEmp.setForeground(Color.BLACK);
        add(choiceEmp);

        try{
            conn c = new conn();
            ResultSet resultset = c.statement.executeQuery("select * from employee");

            while (resultset.next()){
                choiceEmp.add(resultset.getString("empID"));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        table = new JTable();

        try{

            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));


        }catch (Exception e){
            e.printStackTrace();
        }

        JScrollPane jp = new JScrollPane(table);
        jp.setBounds(0,110,900,600);
        add(jp);

        searchbtn = new JButton("Search");
        searchbtn.setBounds(20,70,80,30);
        searchbtn.addActionListener(this);
        add(searchbtn);

        printbtn = new JButton("Print");
        printbtn.setBounds(120,70,80,30);
        printbtn.addActionListener(this);
        add(printbtn);

        updatebtn = new JButton("Update");
        updatebtn.setBounds(220,70,80,30);
        updatebtn.addActionListener(this);
        add(updatebtn);

        backbtn = new JButton("Back");
        backbtn.setBounds(320,70,80,30);
        backbtn.addActionListener(this);
        add(backbtn);


        setSize(900,700);
        setLayout(null);
        setLocation(300,100);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchbtn){
            String query = "select * from employee where empID = '"+choiceEmp.getSelectedItem()+"'";

            try {
                conn c = new conn();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch (Exception E){
                E.printStackTrace();
            }

        } else if (e.getSource() == printbtn) {
            try {
                table.print();

            } catch (PrinterException ex) {

                throw new RuntimeException(ex);
            }

        } else if (e.getSource() == updatebtn) {

            try{

                new UpdateEmployee(choiceEmp.getSelectedItem());
                setVisible(false);

            }catch (Exception E){

                E.printStackTrace();
            }

        } else {

            new Dashboard();
            setVisible(false);
        }

    }

    public static void main(String[] args) {

        new ViewEmployee();

    }
}
