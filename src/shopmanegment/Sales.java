package shopmanegment;

import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Sales extends javax.swing.JFrame {

    Connection ct = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    Statement st = null;

    public Sales() {
        initComponents();
    }

    void submit() {
        if (jTextField1.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Please Enter Customer Name");
            jTextField1.requestFocus();
        } else if (jTextField2.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Please Enter Customer Address...");
            jTextField2.requestFocus();
        } else if (jTextField4.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Please Enter Customer Phone Number...");
            jTextField4.requestFocus();
        } else if (((JTextField) jDateChooser1.getDateEditor().getUiComponent()).getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Please Enter Date...");
        }
    }

    void add() {
        if (jTextField6.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Please Enter Product ID...");
            jTextField6.requestFocus();
        } else if (jTextField8.getText().isEmpty()) {
            JOptionPane.showMessageDialog(rootPane, "Enter Quantaty...");
        } else {
            String id = jTextField6.getText();
            String cata = jTextField17.getText();
            String bname = jTextField5.getText();
            String qu = jTextField8.getText();
            String uprice = jTextField9.getText();
            String tprice = jTextField10.getText();

            DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
            dt.addRow(new Object[]{
                id, cata, bname, qu, uprice, tprice
            });
            clear();
            jTextField12.setText("0");
            jTextField15.setText("0");
        }
    }

    void clear() {
        jTextField6.setText("");
        jTextField3.setText("");
        jTextField5.setText("");
        jTextField7.setText("");
        jTextField8.setText("");
        jTextField11.setText("");
        jTextField9.setText("");
        jTextField10.setText("");
        jTextField17.setText("");
    }

    void fullclear() {
        jTextField1.setText("");
        jTextField2.setText("");
        jTextField3.setText("");
        jTextField4.setText("");
        jTextField5.setText("");
        jTextField6.setText("");
        jTextField7.setText("");
        jTextField8.setText("");
        jTextField9.setText("");
        jTextField10.setText("");
        jTextField11.setText("");
        jTextField12.setText("");
        jTextField13.setText("");
        jTextField14.setText("");
        jTextField15.setText("");
        jTextField17.setText("");
        ((JTextField) jDateChooser1.getDateEditor().getUiComponent()).setText("");
    }

    void SUBMIT() {
        submit();
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        int rcount = dt.getRowCount();
        int c = 0;
        for (; c != rcount; c++) {
            String cId = (String) dt.getValueAt(c, 0);
            String cqu = (String) dt.getValueAt(c, 3);
            String cup = (String) dt.getValueAt(c, 4);
            String ctp = (String) dt.getValueAt(c, 5);
            String name = jTextField1.getText();
            String Address = jTextField2.getText();
            int phone = Integer.parseInt(jTextField4.getText());
            String date = ((JTextField) jDateChooser1.getDateEditor().getUiComponent()).getText();

            String qu = "SELECT `Quantity` FROM `productinformation` WHERE `Product Id`='" + cId + "'";
            contest();
            try {
                ps = ct.prepareCall(qu);
                rs = ps.executeQuery();
                if (rs.next()) {
                    int que = rs.getInt(1);
                    int q = Integer.parseInt(cqu);
                    int u = que - q;
                    String up = "UPDATE `productinformation` SET `Quantity`='" + u + "' WHERE `Product Id`='" + cId + "'";
                    ps = ct.prepareCall(up);
                    int x = ps.executeUpdate();
                    if (x > 0) {
                        JOptionPane.showMessageDialog(rootPane, "...........................^");
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);
            }

            String insert = "INSERT INTO `sales`(`Product ID`,`Quantity`,`Unit Price`,`Total Price`,`Date`,`Customer Name`,`Customer Phone`,`Address`) VALUES('" + cId + "','" + cqu + "','" + cup + "','" + ctp + "','" + date + "','" + name + "','" + phone + "','" + Address + "')";

            try {
                contest();
                ps = ct.prepareCall(insert);
                int x = ps.executeUpdate();

            } catch (SQLException ex) {
                Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        String name = jTextField1.getText();
        String phone = jTextField4.getText();
        String total = jTextField13.getText();
        String dis = jTextField12.getText();
        String paid = jTextField15.getText();
        String due = jTextField14.getText();
        String date = ((JTextField) jDateChooser1.getDateEditor().getUiComponent()).getText();

        String insert = "INSERT INTO `collection`(`Customer Name`,`Mobile`,`Total Amount`,`Discount`,`Paid`,`Due`,`Date`) VALUES('" + name + "','" + phone + "','" + total + "','" + dis + "','" + paid + "','" + due + "','" + date + "')";

        contest();
        try {
            ps = ct.prepareCall(insert);
            int succ = ps.executeUpdate();

            if (succ == 1) {
                JOptionPane.showMessageDialog(rootPane, "Data Add Success");
                String stoke = jTextField11.getText();

                fullclear();
            } else {
                JOptionPane.showMessageDialog(rootPane, "Faild");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);

        }
        int x = Integer.parseInt(due);
        JOptionPane.showMessageDialog(rootPane, "" + x);
        if (x > 0) {
            String insertdue = "INSERT INTO `customer_due`(`Customer Name`,`Contact`,`Paid`,`Due`,`Date`) VALUES('" + name + "','" + phone + "','" + paid + "','" + due + "','" + date + "')";
            contest();
            try {
                ps = ct.prepareCall(insertdue);
                int m = ps.executeUpdate();
                if (m > 0) {
                    JOptionPane.showMessageDialog(rootPane, "Data add in Due Table");
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Somtheing went wrong data not add in due table!!!");
                }
            } catch (SQLException ex) {
                Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    void contest() {
        try {
            ct = DriverManager.getConnection("jdbc:mysql://localhost:3306/shopmanagment", "root", "");
        } catch (SQLException ex) {
            Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jTextField9 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jTextField10 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel15 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jTextField13 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jTextField14 = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jTextField15 = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jTextField16 = new javax.swing.JTextField();
        jTextField17 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(204, 255, 255));
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 3, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SALES INFORMATION");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(0, 10, 1410, 90);

        jButton1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton1.setText("Go Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(20, 40, 130, 30);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel2.setText("Customer Name ");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(30, 110, 130, 30);

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField1KeyPressed(evt);
            }
        });
        jPanel1.add(jTextField1);
        jTextField1.setBounds(160, 110, 450, 30);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel3.setText("Address");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(30, 150, 130, 30);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField2KeyPressed(evt);
            }
        });
        jPanel1.add(jTextField2);
        jTextField2.setBounds(160, 150, 450, 30);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel4.setText("Phone Number");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(30, 190, 130, 30);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel5.setText("Date");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(390, 190, 50, 30);

        jDateChooser1.setDateFormatString("yyyy-MM-dd");
        jDateChooser1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jDateChooser1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jDateChooser1KeyPressed(evt);
            }
        });
        jPanel1.add(jDateChooser1);
        jDateChooser1.setBounds(430, 190, 180, 30);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel6.setText("Product ID");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(30, 250, 90, 30);

        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField4KeyPressed(evt);
            }
        });
        jPanel1.add(jTextField4);
        jTextField4.setBounds(160, 190, 220, 30);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel7.setText("Brand Name");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(320, 250, 100, 30);

        jTextField5.setEditable(false);
        jTextField5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField5);
        jTextField5.setBounds(420, 250, 190, 30);

        jTextField6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField6KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField6KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField6);
        jTextField6.setBounds(120, 250, 190, 30);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel8.setText("Catagory");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(30, 290, 110, 30);

        jTextField3.setEditable(false);
        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField3);
        jTextField3.setBounds(140, 340, 470, 30);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel9.setText("Color");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(330, 290, 90, 30);

        jTextField7.setEditable(false);
        jTextField7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField7);
        jTextField7.setBounds(420, 290, 190, 30);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel10.setText("Quantity");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(30, 380, 90, 30);

        jTextField8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField8KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField8KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField8);
        jTextField8.setBounds(120, 380, 190, 30);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel11.setText("Unit Price");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(30, 430, 90, 30);

        jTextField9.setEditable(false);
        jTextField9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField9);
        jTextField9.setBounds(120, 430, 490, 30);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel12.setText("Total Price");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(30, 470, 90, 30);

        jTextField10.setEditable(false);
        jTextField10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField10);
        jTextField10.setBounds(120, 470, 490, 30);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel13.setText("Product Detils");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(30, 340, 110, 30);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel14.setText("Stoke");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(330, 380, 90, 30);

        jTextField11.setEditable(false);
        jTextField11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField11);
        jTextField11.setBounds(420, 380, 190, 30);

        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton2.setText("Submit");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(790, 510, 100, 40);

        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton3.setText("ADD");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3);
        jButton3.setBounds(120, 530, 100, 40);

        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton4.setText("Edit");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton4);
        jButton4.setBounds(240, 530, 100, 40);

        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton5.setText("Clear");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5);
        jButton5.setBounds(360, 530, 100, 40);

        jButton6.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton6.setText("Full Clear");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton6);
        jButton6.setBounds(480, 530, 120, 40);

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product ID", "Catagory", "Brand Name", "Quantity", "Unit Price", "Total Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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
        jScrollPane2.setViewportView(jTable1);

        jPanel1.add(jScrollPane2);
        jScrollPane2.setBounds(630, 110, 610, 360);
        jPanel1.add(jSeparator2);
        jSeparator2.setBounds(700, 590, 0, 3);

        jSeparator3.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jSeparator3);
        jSeparator3.setBounds(20, 230, 590, 10);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel15.setText("Discount");
        jPanel1.add(jLabel15);
        jLabel15.setBounds(960, 520, 90, 30);

        jTextField12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField12.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField12KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField12KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField12);
        jTextField12.setBounds(1050, 520, 190, 30);

        jTextField13.setEditable(false);
        jTextField13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField13);
        jTextField13.setBounds(1050, 480, 190, 30);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel16.setText("Total Price");
        jPanel1.add(jLabel16);
        jLabel16.setBounds(960, 480, 90, 30);

        jTextField14.setEditable(false);
        jTextField14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField14);
        jTextField14.setBounds(1050, 600, 190, 30);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel17.setText("Due");
        jPanel1.add(jLabel17);
        jLabel17.setBounds(960, 600, 90, 30);

        jTextField15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTextField15.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField15KeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField15KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField15);
        jTextField15.setBounds(1050, 560, 190, 30);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        jLabel18.setText("Paid");
        jPanel1.add(jLabel18);
        jLabel18.setBounds(960, 560, 90, 30);

        jButton8.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jButton8.setText("Delete");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton8);
        jButton8.setBounds(650, 510, 100, 40);

        jTextField16.setEditable(false);
        jTextField16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField16);
        jTextField16.setBounds(420, 290, 190, 30);

        jTextField17.setEditable(false);
        jTextField17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jPanel1.add(jTextField17);
        jTextField17.setBounds(120, 290, 190, 30);

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/shopmanegment/Image/Sales.jpg"))); // NOI18N
        jPanel1.add(jLabel19);
        jLabel19.setBounds(0, 0, 1410, 680);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 1410, 680);

        setSize(new java.awt.Dimension(1424, 689));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        HomePage ob = new HomePage();
        ob.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        int n = JOptionPane.showConfirmDialog(rootPane, "Are you sure!!!!");
        if (n == 0) {
            DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();

            dt.setValueAt(jTextField8.getText(), jTable1.getSelectedRow(), 3);
            dt.setValueAt(jTextField9.getText(), jTable1.getSelectedRow(), 4);
            dt.setValueAt(jTextField10.getText(), jTable1.getSelectedRow(), 5);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        clear();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        fullclear();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        SUBMIT();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        dt.setRowCount(jTable1.getSelectedRow());
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        String stoke = jTextField11.getText();
        int st = Integer.parseInt(stoke);
        String quan = jTextField8.getText();
        int qu = Integer.parseInt(quan);
        if (qu > st) {
            JOptionPane.showMessageDialog(rootPane, "Out of Stoke");
        } else {
            add();
            totalPrice();
        }

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField8KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String stoke = jTextField11.getText();
            int st = Integer.parseInt(stoke);
            String quan = jTextField8.getText();
            int qu = Integer.parseInt(quan);
            if (qu > st) {
                JOptionPane.showMessageDialog(rootPane, "Out of Stoke");
            } else {
                add();
                totalPrice();
                jTextField6.requestFocus();
            }
        }
    }//GEN-LAST:event_jTextField8KeyPressed

    private void jTextField15KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField15KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            SUBMIT();
        }
    }//GEN-LAST:event_jTextField15KeyPressed

    private void jTextField6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField6KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField8.requestFocus();
        }
    }//GEN-LAST:event_jTextField6KeyPressed

    private void jTextField8KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField8KeyReleased
        if (!jTextField8.getText().isEmpty() && !jTextField11.getText().isEmpty()) {
            String stoke = jTextField11.getText();
            int st = Integer.parseInt(stoke);
            String quan = jTextField8.getText();
            int qu = Integer.parseInt(quan);
            if (qu > st) {
                JOptionPane.showMessageDialog(rootPane, "Out of Stoke");
                jTextField8.setText("");
            } else {
                String price = jTextField9.getText();
                int pr = Integer.parseInt(price);
                int tp = (pr * qu);
                jTextField10.setText("" + tp);
            }

        }

    }//GEN-LAST:event_jTextField8KeyReleased

    private void jTextField6KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField6KeyReleased
        contest();
        String se = "SELECT `Product Id` FROM `productinformation` WHERE `Product Id`='" + jTextField6.getText() + "'";
        try {
            ps = ct.prepareCall(se);
            rs = ps.executeQuery(se);
            if (rs.next()) {
                String select = "SELECT `Catagory`,`Brand Name`,`Color`,`Detils`,`Quantity`,`Price` FROM `productinformation` WHERE `Product Id`='" + jTextField6.getText() + "'";
                ps = ct.prepareCall(select);
                rs = ps.executeQuery(select);
                if (rs.next()) {
                    String cat = rs.getString(1);
                    String bn = rs.getString(2);
                    String color = rs.getString(3);
                    String dt = rs.getString(4);
                    String qu = rs.getString(5);
                    String pr = rs.getString(6);

                    jTextField5.setText(bn);
                    jTextField17.setText(cat);
                    jTextField7.setText(color);
                    jTextField3.setText(dt);
                    jTextField11.setText(qu);
                    jTextField9.setText(pr);

                }
            } else {
                jTextField5.setText("");
                jTextField17.setText("");
                jTextField7.setText("");
                jTextField3.setText("");
                jTextField11.setText("");
                jTextField9.setText("");
            }
        } catch (SQLException ex) {
            Logger.getLogger(Sales.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTextField6KeyReleased

    void totalPrice() {
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        int rcount = jTable1.getRowCount();
        int c = 0;
        int price = 0;
        for (; c != rcount; c++) {
            String tp = (String) dt.getValueAt(c, 5);
            int tpr = Integer.parseInt(tp);
            price = price + tpr;
            jTextField13.setText("" + price);
            jTextField14.setText("" + price);
        }
    }

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        DefaultTableModel dt = (DefaultTableModel) jTable1.getModel();
        String id = (String) dt.getValueAt(jTable1.getSelectedRow(), 0);
        String qu = (String) dt.getValueAt(jTable1.getSelectedRow(), 3);
        String price = (String) dt.getValueAt(jTable1.getSelectedRow(), 4);
        String tprice = (String) dt.getValueAt(jTable1.getSelectedRow(), 5);

        jTextField6.setText(id);
        jTextField8.setText(qu);
        jTextField9.setText(price);
        jTextField10.setText(tprice);

    }//GEN-LAST:event_jTable1MouseClicked

    private void jTextField1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField2.requestFocus();
        }
    }//GEN-LAST:event_jTextField1KeyPressed

    private void jTextField2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField2KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField4.requestFocus();
        }
    }//GEN-LAST:event_jTextField2KeyPressed

    private void jTextField4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField4KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jDateChooser1.requestFocus();
        }
    }//GEN-LAST:event_jTextField4KeyPressed

    private void jDateChooser1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jDateChooser1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField6.requestFocus();
        }
    }//GEN-LAST:event_jDateChooser1KeyPressed

    private void jTextField12KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField12KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField15.requestFocus();
        }
    }//GEN-LAST:event_jTextField12KeyPressed

    private void jTextField12KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField12KeyReleased
        if (!jTextField12.getText().isEmpty()) {
            String dis = jTextField12.getText();
            String amm = jTextField13.getText();
            int x = Integer.parseInt(dis);
            int y = Integer.parseInt(amm);
            int z = y - x;
            jTextField14.setText("" + z);
        }
    }//GEN-LAST:event_jTextField12KeyReleased

    private void jTextField15KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField15KeyReleased

        if (!jTextField15.getText().isEmpty()) {
            String amm = jTextField12.getText();
            int x = Integer.parseInt(amm);
            String tamm = jTextField13.getText();
            int m = Integer.parseInt(tamm);
            String paid = jTextField15.getText();
            int y = Integer.parseInt(paid);
            int z = m - y - x;
            jTextField14.setText("" + z);
        }
    }//GEN-LAST:event_jTextField15KeyReleased

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Sales().setVisible(true);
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
    private javax.swing.JButton jButton8;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField15;
    private javax.swing.JTextField jTextField16;
    private javax.swing.JTextField jTextField17;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    // End of variables declaration//GEN-END:variables
}
