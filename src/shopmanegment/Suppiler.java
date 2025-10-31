
package shopmanegment;

import com.mysql.jdbc.Connection;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;


public class Suppiler extends javax.swing.JFrame {

    Connection ct = null;
    PreparedStatement ps = null;
    Statement st = null;
    ResultSet rs = null;
    
    public Suppiler() {
        initComponents();
        showAllData();
    }

    void submit(){
        if(jTextField1.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Bill No is Empty....");
            jTextField1.requestFocus();
        }else if(jTextField2.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Suppiler Name is Empty....");
            jTextField2.requestFocus();
        }else if(jTextField3.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Mobile Number is Empty....");
            jTextField3.requestFocus();
        }else if(jTextField4.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Suppiler E-mail is Empty....");
            jTextField4.requestFocus();
        }else if(jTextField5.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Suppiler Address is Empty....");
            jTextField5.requestFocus();
        }else if(jTextField6.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Total Amount Amount is Empty....");
            jTextField6.requestFocus();
        }else if(jTextField7.getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Paid Amount is Empty....");
            jTextField7.requestFocus();
        }else if(((JTextField)jDateChooser1.getDateEditor().getUiComponent()).getText().isEmpty()){
            JOptionPane.showMessageDialog(rootPane, "Date is Empty....");
            jDateChooser1.requestFocus();
        }else{
            String bill = jTextField1.getText();
            String name = jTextField2.getText();
            String mobile = jTextField3.getText();
            String email = jTextField4.getText();
            String address = jTextField5.getText();
            String tamount = jTextField6.getText();
            String paid = jTextField7.getText();
            String date = ((JTextField)jDateChooser1.getDateEditor().getUiComponent()).getText();
            
            String insertqu = "INSERT INTO `supplier`(`Bill No.`,`Supplier Name`,`Phone Number`,`E-mail`,`Address`,`Total Amount`,`Paid`,`Date`)values('"+bill+"','"+name+"','"+mobile+"','"+email+"','"+address+"','"+tamount+"','"+paid+"','"+date+"')";
            contest();
            
            try {
                ps = ct.prepareCall(insertqu);
                int x = ps.executeUpdate();
                if(x>0){
                    JOptionPane.showMessageDialog(rootPane, "Data add sucess...");
                    showAllData();
                }else{
                    JOptionPane.showMessageDialog(rootPane, "Faild");
                }
            } catch (SQLException ex) {
                Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            clear();
        }
    }
    
    void clear(){
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
        ((JTextField)jDateChooser1.getDateEditor().getUiComponent()).setText("");
    }
    
    void contest(){
        try {
            ct = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/shopmanagment", "root", "");
        } catch (SQLException ex) {
            Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    void showAllData(){
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        dt.setRowCount(0);
        String s = "select `Bill No.`,`Supplier Name`,`Phone Number`,`E-mail`,`Address`,`Total Amount`,`Paid`,`Date` from `supplier`";
        contest();
        try {
            st = ct.prepareCall(s);
            rs = st.executeQuery(s);
            while(rs.next()){
                dt.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getInt(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getInt(6),
                    rs.getInt(7),
                    rs.getString(8),
                });
            }
        } catch (SQLException ex) {
            Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 255, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SUPPILER DETILS");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 20, 940, 40);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Bill No");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(20, 120, 170, 40);

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField1);
        jTextField1.setBounds(140, 120, 300, 40);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Suppiler Name");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(20, 170, 170, 40);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField2);
        jTextField2.setBounds(140, 170, 300, 40);

        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField3);
        jTextField3.setBounds(140, 220, 300, 40);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Phone Number");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(20, 220, 170, 40);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("E-mail");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(20, 270, 170, 40);

        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField4);
        jTextField4.setBounds(140, 270, 300, 40);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Address");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(20, 320, 170, 40);

        jTextField5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField5);
        jTextField5.setBounds(140, 320, 300, 40);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Date");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(20, 470, 170, 40);

        jTextField7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField7ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField7);
        jTextField7.setBounds(140, 420, 300, 40);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Paid");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(20, 420, 170, 40);

        jDateChooser1.setDateFormatString("yyyy-MM-dd");
        jDateChooser1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jDateChooser1);
        jDateChooser1.setBounds(140, 470, 300, 40);

        jButton1.setBackground(new java.awt.Color(153, 255, 153));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jButton1.setText("Edit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(210, 540, 100, 40);

        jButton2.setBackground(new java.awt.Color(153, 255, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jButton2.setText("Clear");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(320, 540, 100, 40);

        jButton3.setBackground(new java.awt.Color(153, 255, 153));
        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(1110, 540, 110, 40);

        jTable1.setBackground(new java.awt.Color(213, 242, 180));
        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Bill No", "Suppiler Name", "Phone Number", "E-mail", "Address", "Total Amount", "Paid", "Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(460, 170, 760, 350);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 15)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Total Amount");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(20, 370, 170, 40);

        jTextField6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField6ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField6);
        jTextField6.setBounds(140, 370, 300, 40);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Home");
        jLabel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel10MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel10);
        jLabel10.setBounds(20, 20, 80, 40);

        jButton4.setBackground(new java.awt.Color(153, 255, 153));
        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jButton4.setText("Submit");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(90, 540, 110, 40);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Search");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(490, 120, 140, 40);

        jTextField8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField8KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField8);
        jTextField8.setBounds(580, 120, 600, 40);

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/shopmanegment/Image/Supplier.jpg"))); // NOI18N
        jPanel1.add(jLabel11);
        jLabel11.setBounds(0, 0, 1300, 720);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1300, 720);

        setSize(new java.awt.Dimension(1309, 720));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       int d = JOptionPane.showConfirmDialog(rootPane, "Are your sure delete this data...!");
       if(d==0){
           contest();
           String de = "DELETE FROM `supplier` WHERE `Bill No.`='"+jTextField1.getText()+"'";
           try {
               ps = ct.prepareCall(de);
               int m = ps.executeUpdate();
               if(m>0){
                   JOptionPane.showMessageDialog(rootPane, "Data delete sucessfull...", "ststus", JOptionPane.WARNING_MESSAGE);
                   showAllData();
               }else{
                   JOptionPane.showMessageDialog(rootPane, "Somthing went wrong...");
               }
           } catch (SQLException ex) {
               Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
           }
       }
      
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       clear();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        String ebill =  dt.getValueAt(jTable1.getSelectedRow(), 0).toString();
        String ename = (String) dt.getValueAt(jTable1.getSelectedRow(), 1);
        String emobile = (String) dt.getValueAt(jTable1.getSelectedRow(), 2).toString();
        String eemil = (String) dt.getValueAt(jTable1.getSelectedRow(), 3);
        String eaddress = dt.getValueAt(jTable1.getSelectedRow(), 4).toString();
        String etamount =  dt.getValueAt(jTable1.getSelectedRow(), 5).toString();
        String epaid = dt.getValueAt(jTable1.getSelectedRow(), 6).toString();
        String edate = (String) dt.getValueAt(jTable1.getSelectedRow(), 7);
        
        jTextField1.setText(ebill);
        jTextField2.setText(ename);
        jTextField3.setText(emobile);
        jTextField4.setText(eemil);
        jTextField5.setText(eaddress);
        jTextField6.setText(etamount);
        jTextField7.setText(epaid);
        ((JTextField)jDateChooser1.getDateEditor().getUiComponent()).setText(edate);
        
        
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        contest();
        String up ="UPDATE `supplier`SET `Bill No.` = '"+jTextField1.getText()+"',`Supplier Name` = '"+jTextField2.getText()+"',`Phone Number` = '"+jTextField3.getText()+"',`E-mail` = '"+jTextField4.getText()+"',`Address` = '"+jTextField5.getText()+"',`Total Amount` = '"+jTextField6.getText()+"',`Paid` = '"+jTextField7.getText()+"',`Date` = '"+((JTextField)jDateChooser1.getDateEditor().getUiComponent()).getText()+"'WHERE `Bill No.` = '"+jTextField1.getText()+"';";
        try {
            ps = ct.prepareCall(up);
            int x = ps.executeUpdate();
            if(x>0){
                JOptionPane.showMessageDialog(rootPane, "Edit Sucess");
                showAllData();
            }else{
                JOptionPane.showMessageDialog(rootPane, "Somtheing went Wrong");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel10MouseClicked
        HomePage ob = new HomePage();
        ob.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel10MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        submit();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTextField8KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField8KeyReleased
        String search = jTextField8.getText();
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        dt.setRowCount(0);
        
        String se = "SELECT `Bill No.`,`Supplier Name`,`Phone Number`,`E-mail`,`Address`,`Total Amount`,`Paid`,`Date` FROM `supplier` WHERE `Bill No.` LIKE '"+search+"%' OR `Supplier Name` LIKE '"+search+"%' OR `Phone Number` LIKE '"+search+"%'";
        try {
            st = ct.prepareCall(se);
            rs = st.executeQuery(se);
            while(rs.next()){
                dt.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getInt(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getInt(6),
                    rs.getInt(7),
                    rs.getString(8)
                });
            }
        } catch (SQLException ex) {
            Logger.getLogger(Suppiler.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTextField8KeyReleased

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Suppiler().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    // End of variables declaration//GEN-END:variables
}
