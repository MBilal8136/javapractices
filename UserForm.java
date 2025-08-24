import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


public Calss UserForm extends JFrame {
   JTextField nameField, ageField, rollField, addressField;
   JTable table;
   DefaultTableModel model;
   Connection con;
  
   public UserForm(){
    
       setTitle("User Form");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  
         
         JPanel panel = new JPanel(new GridLayout(4,2));

         // input fields
         panel.add(new JLabel("Name:"));
         nameField = new JTextField();
         panel.add(nameField);

         panel.add(new JLabel("Age:"));
         ageField = new JTextField();
         panel.add(ageField);

         panel.add(new JLabel("Roll No:"));
         rollField = new JTextField();
         panel.add(rollField);


         panel.add(new JLabel("Address:"));
         addressField =new JTextField();
         panel.add(addressField);

         add(panel, BorderLayout.NORTH);

         model =new DefaultTableModel( new String[]{"Name", "Age", "Roll No", "Address"}, 0);
         table = new JTable(model);
         JScrollPane scrollPane = new JScrollPane(table);
         add(scrollPane, BorderLayout.CENTER);


         try {
             con = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_database_name", "your_username", "your_password");
             System.out.println("Database connected successfully");

         } catch (SQLException e) {
             e.printStackTrace();
         }


         JButton addButton = new JButton("Add User");

         addButton.addActionListener((ActionEvent e) e->{
              String name = nameField.getText();
              int age = Integer.parseInt(ageField.getText());
              int rollNo = Integer.parseInt(rollField.getText());
              String address = addressField.getText();


                if(name.isEmpty() || age.isEmpty() || rollNo.isEmpty() || address.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {

                    String query = "INSERT INTO users (name, age, roll_no, address) VALUES (?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(query);
                    pst.setString(1, name);
                    pst.setInt(2, age);
                    pst.setInt(3, rollNo);
                    pst.setString(4, address);
                    pst.executeUpdate();

                    model.addRow(new Object[]{name, age, rollNo, address});
                    JOptionPane.showMessageDialog(this, "User added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                      loadUser();


                    nameField.setText("");
                    ageField.setText("");
                    rollField.setText("");
                    addressField.setText("");

                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error adding user", "Error", JOptionPane.ERROR_MESSAGE);
                }
            
         });

   }

   void loadUser(){
   

     model.setRowCount(0); // Clear existing rows
     statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM users");

        try {
            while (rs.next()) {
                String name = rs.getString("name");
                int age = rs.getInt("age");
                int rollNo = rs.getInt("roll_no");
                String address = rs.getString("address");
    
                model.addRow(new Object[]{name, age, rollNo, address});
            }

   }
   catch(SQLException e) {
       e.printStackTrace();
   } finally {
       try {
           rs.close();
           stmt.close();
       } catch (SQLException e) {
           e.printStackTrace();
       }
   }
   }

   public static void main(String[] args){

        UserForm userForm = new UserForm();
   }

}


    
 
  