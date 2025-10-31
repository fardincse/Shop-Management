package shopmanegment;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;

public class Productinformation extends javax.swing.JFrame {

    Connection ct = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Statement st = null;

    public Productinformation() {
        initComponents();
        showdata();
    }

    void submitdata() {
        if (jTextField1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Product ID is Empty...");
            jTextField1.requestFocus();
        } else if (jComboBox1.getSelectedIndex() < 1) {
            JOptionPane.showMessageDialog(rootPane, "Please Select a Catagory...");
        } else if (jTextField2.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Brand Name is Empty...");
            jTextField2.requestFocus();
        } else if (jComboBox2.getSelectedIndex() < 1) {
            JOptionPane.showMessageDialog(rootPane, "Please Select a Color...");
        } else if (jTextField4.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Price is Empty...");
            jTextField4.requestFocus();
        } else {
            String id = jTextField1.getText();
            String Catagory = jComboBox1.getSelectedItem().toString();
            String name = jTextField2.getText();
            String Color = jComboBox2.getSelectedItem().toString();
            String dt = jTextField3.getText();
            String price = jTextField4.getText();

            String seq = "SELECT `Product Id` FROM `productinformation` WHERE `Product Id`='" + jTextField1.getText() + "'";
            try {
                ps = ct.prepareCall(seq);
                rs = ps.executeQuery(seq);
                if (rs.next()) {
                    String se = "SELECT `Quantity` FROM `productinformation` WHERE `Product Id`='" + jTextField1.getText() + "'";
                    ps = ct.prepareCall(se);
                    rs = ps.executeQuery(se);
                    if (rs.next()) { 
                        String qu = jTextField6.getText();
                        int a = Integer.parseInt(rs.getString(1));
                        int b = Integer.parseInt(qu);
                        int quantity = a + b;
                        String upq = "UPDATE `productinformation` SET `Quantity`='" + quantity + "' WHERE `Product Id`='" + jTextField1.getText() + "'";
                        try {
                            ps = ct.prepareCall(upq);
                            int x = ps.executeUpdate();
                            if (x > 0) {
                                JOptionPane.showMessageDialog(rootPane, "Data Add Success");
                                cleardata();
                                jTextField1.requestFocus();
                            } else {
                                JOptionPane.showMessageDialog(rootPane, "Faild");
                            }
                        } catch (SQLException ex) {
                            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }

                } else {
                    String insertQy = "INSERT INTO `productinformation`(`Product Id`,`Catagory`,`Brand Name`,`Color`,`Detils`,`Price`) VALUE ('" + id + "','" + Catagory + "','" + name + "','" + Color + "','" + dt + "','" + price + "')";
                    contest();
                    try {
                        ps = ct.prepareCall(insertQy);
                        int x = ps.executeUpdate();
                        if (x > 0) {
                            JOptionPane.showMessageDialog(rootPane, "Data Add Success");
                            cleardata();
                            jTextField1.requestFocus();
                        } else {
                            JOptionPane.showMessageDialog(rootPane, "Faild");
                        }
                    } catch (SQLException ex) {
                        Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }

    void cleardata() {
        jTextField1.setText("");
        jComboBox1.setSelectedIndex(0);
        jTextField2.setText("");
        jComboBox2.setSelectedIndex(0);
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField6.setText("");
    }

    void showdata() {
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        dt.setRowCount(0);

        String inq = "SELECT `Product Id`,`Catagory`,`Brand Name`,`Color`,`Detils`,`Quantity`,`Price` FROM `productinformation`";
        contest();
        try {
            st = ct.prepareCall(inq);
            rs = st.executeQuery(inq);
            while (rs.next()) {
                dt.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getInt(6),
                    rs.getInt(7)

                });
            }
        } catch (SQLException ex) {
            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
        }

        String catq = "SELECT `Catagori` FROM `catagoryinfo`";
        try {
            st = ct.prepareCall(catq);
            rs = st.executeQuery(catq);
            while (rs.next()) {
                jComboBox1.addItem(rs.getString(1));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
        }

        String coq = "SELECT `color` FROM `color`";
        try {
            st = ct.prepareCall(coq);
            rs = st.executeQuery(coq);
            while (rs.next()) {
                jComboBox2.addItem(rs.getString(1));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    void contest() {
        try {
            ct = DriverManager.getConnection("jdbc:mysql://localhost:3306/shopmanagment", "root", "");
        } catch (SQLException ex) {
            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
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
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(102, 255, 204));
        jPanel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 255, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("PRODUCT INFORMATION");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 30, 1370, 70);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Catagory");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(50, 200, 170, 40);

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField1);
        jTextField1.setBounds(190, 120, 290, 40);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Product ID");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(50, 120, 170, 40);

        jComboBox1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a Catagory" }));
        jPanel1.add(jComboBox1);
        jComboBox1.setBounds(190, 200, 290, 40);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Brand Name");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(50, 250, 170, 40);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField2);
        jTextField2.setBounds(190, 250, 290, 40);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Color");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(50, 330, 170, 40);

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a Color" }));
        jPanel1.add(jComboBox2);
        jComboBox2.setBounds(190, 330, 290, 40);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Product Detils");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(50, 380, 170, 40);

        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField3);
        jTextField3.setBounds(190, 380, 290, 40);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Price");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(50, 480, 110, 40);

        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField4KeyPressed(evt);
            }
        });
        jPanel1.add(jTextField4);
        jTextField4.setBounds(190, 480, 290, 40);

        jButton1.setBackground(new java.awt.Color(153, 255, 255));
        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 20)); // NOI18N
        jButton1.setText("Delete");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(980, 600, 180, 40);

        jButton2.setBackground(new java.awt.Color(51, 255, 153));
        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 20)); // NOI18N
        jButton2.setText("Submit");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(360, 530, 120, 50);

        jButton3.setBackground(new java.awt.Color(51, 255, 153));
        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 20)); // NOI18N
        jButton3.setText("Edit");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(210, 530, 120, 50);

        jTable1.setBackground(new java.awt.Color(204, 255, 204));
        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Catagory", "Brand Name", "Color", "Product Detils", "Quantity", "Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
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
        jScrollPane1.setBounds(490, 160, 760, 420);

        jButton4.setBackground(new java.awt.Color(204, 204, 204));
        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton4.setText("ADD Color");
        jButton4.setBorderPainted(false);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(360, 290, 120, 40);

        jButton5.setBackground(new java.awt.Color(204, 204, 204));
        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jButton5.setText("ADD Catagory");
        jButton5.setBorderPainted(false);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(340, 160, 130, 40);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Home");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel8);
        jLabel8.setBounds(50, 40, 100, 50);

        jButton6.setBackground(new java.awt.Color(51, 255, 153));
        jButton6.setFont(new java.awt.Font("Segoe UI", 3, 20)); // NOI18N
        jButton6.setText("Clear");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6);
        jButton6.setBounds(50, 530, 120, 50);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel9.setText("Delete Selected Item Click");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(650, 590, 310, 60);

        jTextField5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField5KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField5);
        jTextField5.setBounds(620, 110, 590, 40);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Search");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(540, 110, 100, 40);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Quantity");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(50, 430, 140, 40);

        jTextField6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField6);
        jTextField6.setBounds(190, 430, 290, 40);

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/shopmanegment/Image/ProductInfo.jpg"))); // NOI18N
        jPanel1.add(jLabel11);
        jLabel11.setBounds(0, 0, 1370, 680);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1370, 680);

        setSize(new java.awt.Dimension(1382, 684));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        Catagory ct = new Catagory();
        ct.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Color cl = new Color();
        cl.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        submitdata();
        showdata();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int d = JOptionPane.showConfirmDialog(rootPane, "Are you sure deletet this data");
        if (d == 0) {
            contest();
            String de = "DELETE FROM `productinformation` WHERE `Product Id`='" + jTextField1.getText() + "'";
            try {
                ps = ct.prepareCall(de);
                int m = ps.executeUpdate();
                if (m > 0) {
                    JOptionPane.showMessageDialog(rootPane, "Data Delete Sucessfull", "Status", JOptionPane.WARNING_MESSAGE);
                    showdata();
                }
            } catch (SQLException ex) {
                Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        HomePage ob = new HomePage();
        ob.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        cleardata();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        String pid = dt.getValueAt(jTable1.getSelectedRow(), 0).toString();
        String pct = (String) dt.getValueAt(jTable1.getSelectedRow(), 1);
        String pbn = (String) dt.getValueAt(jTable1.getSelectedRow(), 2);
        String pco = (String) dt.getValueAt(jTable1.getSelectedRow(), 3);
        String ppd = (String) dt.getValueAt(jTable1.getSelectedRow(), 4);
        String ppq = dt.getValueAt(jTable1.getSelectedRow(), 5).toString();
        String ppr = dt.getValueAt(jTable1.getSelectedRow(), 6).toString();

        jTextField1.setText(pid);
        jComboBox1.setSelectedItem(pct);
        jTextField2.setText(pbn);
        jComboBox2.setSelectedItem(pco);
        jTextField3.setText(ppd);
        jTextField6.setText(ppq);
        jTextField4.setText(ppr);
    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField5KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField5KeyReleased
        String search = jTextField5.getText();
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        dt.setRowCount(0);

        String se = "SELECT `Product Id`,`Catagory`,`Brand Name`,`Color`,`Detils`,`Quantity`,`Price` FROM `productinformation` WHERE `Product Id` LIKE '" + search + "%' OR `Catagory` LIKE '" + search + "%' OR `Brand Name` LIKE '" + search + "%'";
        try {
            st = ct.prepareCall(se);
            rs = st.executeQuery(se);
            while (rs.next()) {
                dt.addRow(new Object[]{
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4),
                    rs.getString(5),
                    rs.getInt(6),
                    rs.getInt(7)
                });
            }
        } catch (SQLException ex) {
            Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTextField5KeyReleased

    private void jTextField4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            submitdata();
            showdata();
        }
    }//GEN-LAST:event_jTextField4KeyPressed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        int d = JOptionPane.showConfirmDialog(rootPane, "Are you sure!!!!");
        if(d==0){
            contest();
            String up = "UPDATE `productinformation` SET `Catagory`='"+jComboBox1.getSelectedItem()+"',`Brand Name`='"+jTextField2.getText()+"',`Color`='"+jComboBox2.getSelectedItem()+"',`Detils`='"+jTextField3.getText()+"',`Quantity`='"+jTextField6.getText()+"',`Price`='"+jTextField4.getText()+"' WHERE `Product Id` = '"+jTextField1.getText()+"'";
            
            try {
                ps = ct.prepareCall(up);
                int n = ps.executeUpdate();
                if(n>0){
                    JOptionPane.showMessageDialog(rootPane, "Update Success...");
                    showdata();
                }else{
                    JOptionPane.showMessageDialog(rootPane, "Somthing went wrong!!!!");
                }
            } catch (SQLException ex) {
                Logger.getLogger(Productinformation.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Productinformation().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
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
    // End of variables declaration//GEN-END:variables
}
