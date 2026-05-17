/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projectx6h_k2;

import java.io.File;
import java.sql.*;
import java.util.HashMap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import com.toedter.calendar.JDateChooser;
import koneksi.koneksi;



import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author upd
 */
public class formpeminjaman extends javax.swing.JFrame {
    private Connection conn = new koneksi ().connect();
    private DefaultTableModel tabmode;    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(formpeminjaman.class.getName());

    /**
     * Creates new form formpeminjaman
     */
        public formpeminjaman() {
        initComponents();
        datatable();
        this.setLocationRelativeTo(null);
        
            tfidpeminjaman.addKeyListener(new java.awt.event.KeyAdapter() {
                @Override
                public void keyReleased(java.awt.event.KeyEvent evt) {
                    cariNamaAnggota();
                }
            });
        
    }

        protected void aktif(){
        tfidpeminjaman.setEnabled(true);
        tfanggota.setEnabled(true);
        tfidpeminjaman.requestFocus();
    }
        
        private void kosong() {
        tfidpeminjaman.setText("");
        tfanggota.setText("");
        tfidbuku.setText("");
        tfjudul.setText("");
        tglpinjam.setDate(null);
        tglkembali.setDate(null);
        tfidpeminjaman.requestFocus();
    }
 
        public void tampil_buku() {
            String idBuku = tfidbuku.getText().trim();
                if (idBuku.isEmpty()) {
                    tfjudul.setText("");
                    return;
                }

                try {
                    String sql = "SELECT judul FROM buku WHERE idbuku = ?";
                    PreparedStatement pst = conn.prepareStatement(sql);
                    pst.setString(1, idBuku);
                    ResultSet rs = pst.executeQuery();

                    if (rs.next()) {
                        tfjudul.setText(rs.getString("judul"));
                        tfidanggota1.requestFocus(); 
                    } else {
                        tfjudul.setText("");
                        JOptionPane.showMessageDialog(this, "ID Buku tidak ditemukan di database!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                        tfidbuku.requestFocus();
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error sistem relasi buku: " + e.getMessage());
                }
        }
        
        public void tampil_anggota() {
        String idAnggota = tfidanggota1.getText().trim();
            if (idAnggota.isEmpty()) {
                tfanggota.setText("");
                return;
            }

            try {
                String sql = "SELECT nmanggota FROM anggota WHERE idanggota = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, idAnggota);
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    tfanggota.setText(rs.getString("nmanggota"));
                    tglpinjam.requestFocus(); 
                } else {
                    tfanggota.setText("");
                    JOptionPane.showMessageDialog(this, "ID Anggota tidak ditemukan di database!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    tfidanggota1.requestFocus();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error sistem relasi anggota: " + e.getMessage());
            }
        }
        
    private void cariAnggota() {
        String sql = "select nama from anggota where idanggota = '" + tfidpeminjaman.getText() + "'";
        try {
            Statement stat = conn.createStatement();
            ResultSet hasil = stat.executeQuery(sql);
            if (hasil.next()) {
                tfanggota.setText(hasil.getString("nama"));
            } else {
                tfanggota.setText(""); 
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data anggota: " + e);
        }
    }

    private void cariBuku() {
        String sql = "select judul from buku where idbuku = '" + tfidbuku.getText() + "'";
        try {
            Statement stat = conn.createStatement();
            ResultSet hasil = stat.executeQuery(sql);
            if (hasil.next()) {
                tfjudul.setText(hasil.getString("judul"));
            } else {
                tfjudul.setText(""); 
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal mencari data buku: " + e);
        }
    }
        
        
    protected void datatable(){
    Object[] Baris = {"ID Anggota","Nama Anggota","ID Buku","Judul Buku","Tanggal Pinjam","Tanggal Kembali"};
    tabmode = new DefaultTableModel(null, Baris);
    tabelpeminjaman.setModel(tabmode);
    String sql = "select * from peminjaman";
    try{
        java.sql.Statement stat = conn.createStatement();
        ResultSet hasil = stat.executeQuery(sql);
        while(hasil.next()){
            String a = hasil.getString("idanggota");
            String b = hasil.getString("nmanggota");
            String c = hasil.getString("idbuku");
            String d = hasil.getString("nmbuku");
            String e = hasil.getString("tglpinjam");
            String f = hasil.getString("tglkembali");
            String[] data={a,b,c,d,e,f};
            tabmode.addRow(data);
            }
            }catch (Exception e){ 
            }
        }              
        
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        tfidpeminjaman = new javax.swing.JTextField();
        tfanggota = new javax.swing.JTextField();
        tfidbuku = new javax.swing.JTextField();
        tfjudul = new javax.swing.JTextField();
        tglpinjam = new com.toedter.calendar.JDateChooser();
        tglkembali = new com.toedter.calendar.JDateChooser();
        bsave = new javax.swing.JButton();
        bedit = new javax.swing.JButton();
        bdelete = new javax.swing.JButton();
        bclear = new javax.swing.JButton();
        bexit = new javax.swing.JButton();
        bprint = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        tfidanggota1 = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        tfcari = new javax.swing.JTextField();
        bcari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelpeminjaman = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setBackground(new java.awt.Color(0, 102, 102));
        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("DATA PEMINJAMAN BUKU PERPUSTAKAAN");
        jLabel1.setOpaque(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("ID Peminjaman");

        jLabel3.setText("Nama Anggota");

        jLabel4.setText("ID Buku");

        jLabel5.setText("Judul Buku");

        jLabel6.setText("Tanggal Pinjam");

        jLabel7.setText("Tanggal Kembali");

        tfidpeminjaman.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfidpeminjamanKeyPressed(evt);
            }
        });

        tfidbuku.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfidbukuKeyPressed(evt);
            }
        });

        tglpinjam.setDateFormatString("yyyy-MM-dd");

        tglkembali.setDateFormatString("yyyy-MM-dd");

        bsave.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bsave.setText("Save");
        bsave.addActionListener(this::bsaveActionPerformed);

        bedit.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bedit.setText("Edit");
        bedit.addActionListener(this::beditActionPerformed);

        bdelete.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bdelete.setText("Delete");
        bdelete.addActionListener(this::bdeleteActionPerformed);

        bclear.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bclear.setText("Clear");
        bclear.addActionListener(this::bclearActionPerformed);

        bexit.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bexit.setText("Exit");
        bexit.addActionListener(this::bexitActionPerformed);

        bprint.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        bprint.setText("Print");
        bprint.addActionListener(this::bprintActionPerformed);

        jLabel9.setText("ID Anggota");

        tfidanggota1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfidanggota1KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(24, 24, 24)
                                .addComponent(tglpinjam, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(tglkembali, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(bsave)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bedit)
                        .addGap(6, 6, 6)
                        .addComponent(bdelete)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bclear)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bprint)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(bexit)
                        .addGap(24, 24, 24))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel9))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(tfidpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfidbuku, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfidanggota1, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(tfanggota, javax.swing.GroupLayout.DEFAULT_SIZE, 257, Short.MAX_VALUE)
                            .addComponent(tfjudul))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(tfidpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(tfidanggota1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(tfanggota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(tfidbuku, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(tfjudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6)
                    .addComponent(tglpinjam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(tglkembali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bsave)
                    .addComponent(bedit)
                    .addComponent(bdelete)
                    .addComponent(bclear)
                    .addComponent(bexit)
                    .addComponent(bprint))
                .addGap(26, 26, 26))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel8.setText("Kata kunci pencarian");

        bcari.setText("Cari");
        bcari.addActionListener(this::bcariActionPerformed);

        tabelpeminjaman.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tabelpeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelpeminjamanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tabelpeminjaman);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 551, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(tfcari, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bcari)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(tfcari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bcari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(139, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void bexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bexitActionPerformed
        // TODO add your handling code here:
        new formperpus().show();
        dispose();
    }//GEN-LAST:event_bexitActionPerformed

    private void bsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bsaveActionPerformed
        // TODO add your handling code here:
        String sql = "INSERT INTO peminjaman (idpeminjaman, idbuku, nmbuku, idanggota, nmanggota, tglpinjam, tglkembali) VALUES (?, ?, ?, ?, ?, ?, ?)";

            try {
                // Validasi data kosong sebelum melakukan query database
                if (tfidpeminjaman.getText().trim().isEmpty() || tfidbuku.getText().trim().isEmpty() || 
                    tfjudul.getText().trim().isEmpty() || tfidanggota1.getText().trim().isEmpty() || 
                    tfanggota.getText().trim().isEmpty() || tglpinjam.getDate() == null || tglkembali.getDate() == null) {

                    JOptionPane.showMessageDialog(this, "Semua data harus diisi dan divalidasi dengan menekan Enter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                PreparedStatement stat = conn.prepareStatement(sql);
                stat.setString(1, tfidpeminjaman.getText().trim());
                stat.setString(2, tfidbuku.getText().trim());
                stat.setString(3, tfjudul.getText().trim());
                stat.setString(4, tfidanggota1.getText().trim());
                stat.setString(5, tfanggota.getText().trim());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                String fd = sdf.format(tglpinjam.getDate());
                String fk = sdf.format(tglkembali.getDate());

                stat.setString(6, fd);
                stat.setString(7, fk);

                stat.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan ke Database");

                kosong();    
                datatable();   
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Data Gagal Disimpan: " + e.getMessage(), "Error Database", JOptionPane.ERROR_MESSAGE);
            }
    }//GEN-LAST:event_bsaveActionPerformed

    private void beditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_beditActionPerformed
        // TODO add your handling code here:
        String sql = "update peminjaman set nmanggota=?, idbuku=?, nmbuku=?, tglpinjam=?, tglkembali=? where idanggota=?";       
        try {
            PreparedStatement stat = conn.prepareStatement(sql);
            stat.setString(1, tfanggota.getText());
            stat.setString(2, tfidbuku.getText());
            stat.setString(3, tfjudul.getText());
           
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String tanggal1 = sdf.format(tglpinjam.getDate());
            String tanggal2 = sdf.format(tglkembali.getDate());

            stat.setString(4, tanggal1);        
            stat.setString(5, tanggal2);            
            
            stat.setString(6, tfidpeminjaman.getText());
            stat.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data Berhasil diubah");
            kosong();
            tfidpeminjaman.requestFocus();
            datatable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal Diubah "+e);
        }    
        
    }//GEN-LAST:event_beditActionPerformed

    private void bclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bclearActionPerformed
        // TODO add your handling code here:
        kosong();
        datatable();    
    }//GEN-LAST:event_bclearActionPerformed

    private void bdeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdeleteActionPerformed
        // TODO add your handling code here:
        Object[] options = {"Yes", "No", "Cancel"};
        int ok = JOptionPane.showConfirmDialog(null, "Yakin akan Menghapus?", "Konfirmasi Dialog", JOptionPane.YES_NO_CANCEL_OPTION);
        if (ok == 0) {
            String sql = "delete from peminjaman where idanggota ='" + tfidpeminjaman.getText() + "'";
            try {
                PreparedStatement stat = conn.prepareStatement(sql);
                stat.executeUpdate();
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
                kosong();
                tfidpeminjaman.requestFocus();
                datatable();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Data Gagal Dihapus " + e);
            }
        }              
        
    }//GEN-LAST:event_bdeleteActionPerformed

    private void bcariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bcariActionPerformed
        // TODO add your handling code here:
        Object[] Baris = {"ID Anggota","Nama Anggota","ID Buku","Judul Buku","Tanggal Pinjam","Tanggal Kembali"};
        tabmode = new DefaultTableModel(null, Baris);
        tabelpeminjaman.setModel(tabmode);
        String sql = "select * from peminjaman where nmanggota like '%"+tfcari.getText()+"%' OR idbuku like '%"+tfcari.getText()+"%' OR nmbuku like '%"+tfcari.getText()+"%'";
        try {
            java.sql.Statement stat = conn.createStatement();
            ResultSet hasil = stat.executeQuery(sql);
            while(hasil.next()){
                String a = hasil.getString("idanggota");
                String b = hasil.getString("nmanggota");
                String c = hasil.getString("idbuku");
                String d = hasil.getString("nmbuku");
                String e = hasil.getString("tglpinjam");
                String f = hasil.getString("tglkembali");

                String[] data={a,b,c,d,e,f,};
                tabmode.addRow(data);
            }
        } catch (Exception e) {
        }                    
        
    }//GEN-LAST:event_bcariActionPerformed

    private void tabelpeminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelpeminjamanMouseClicked
        // TODO add your handling code here:
        int bar = tabelpeminjaman.getSelectedRow();
        String a = tabmode.getValueAt(bar, 0).toString();
        String b = tabmode.getValueAt(bar, 1).toString();
        String c = tabmode.getValueAt(bar, 2).toString();
        String d = tabmode.getValueAt(bar, 3).toString();
        String e = tabmode.getValueAt(bar, 4).toString();
        String f = tabmode.getValueAt(bar, 5).toString();

        tfidpeminjaman.setText(a);
        tfanggota.setText(b);
        tfidbuku.setText(c);        
        tfjudul.setText(d);        
       try {
        java.util.Date tgl1 = new SimpleDateFormat("yyyy-MM-dd").parse(e);
        tglpinjam.setDate(tgl1);
        
        java.util.Date tgl2 = new SimpleDateFormat("yyyy-MM-dd").parse(f);
        tglkembali.setDate(tgl2);
    } catch (Exception ex) {
        System.out.println("Error set tanggal: " + ex.getMessage());
    }
        
    }//GEN-LAST:event_tabelpeminjamanMouseClicked

    private void bprintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bprintActionPerformed
        // TODO add your handling code here:
        try{
            String cetak = "src/projectx6h_k2/PeminjamanBuku.jasper";
            HashMap parameter = new HashMap();
            File report_file = new File(cetak);
            JasperReport jasperReport = (JasperReport) JRLoader.loadObject(report_file);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameter, conn);
            JasperViewer.viewReport(jasperPrint,false);
            JasperViewer.setDefaultLookAndFeelDecorated(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage());
        }
    }//GEN-LAST:event_bprintActionPerformed

    private void cariNamaAnggota() {
        String sql = "select nmanggota from anggota where idanggota = ?";
        try {
            PreparedStatement stat = conn.prepareStatement(sql);
            stat.setString(1, tfidpeminjaman.getText());
            ResultSet rs = stat.executeQuery();

            if (rs.next()) {
                tfanggota.setText(rs.getString("nmanggota"));
            } else {
                tfanggota.setText(""); 
            }
        } catch (SQLException e) {
            System.out.println("Error otomatis nama: " + e.getMessage());
        }
    }
    
    
    private void tfidbukuKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfidbukuKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        tampil_buku();
    }
    }//GEN-LAST:event_tfidbukuKeyPressed

    private void tfidpeminjamanKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfidpeminjamanKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        tampil_anggota();
    }
    }//GEN-LAST:event_tfidpeminjamanKeyPressed

    private void tfidanggota1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfidanggota1KeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        tampil_anggota();
    }
    }//GEN-LAST:event_tfidanggota1KeyPressed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new formpeminjaman().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bcari;
    private javax.swing.JButton bclear;
    private javax.swing.JButton bdelete;
    private javax.swing.JButton bedit;
    private javax.swing.JButton bexit;
    private javax.swing.JButton bprint;
    private javax.swing.JButton bsave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabelpeminjaman;
    private javax.swing.JTextField tfanggota;
    private javax.swing.JTextField tfcari;
    private javax.swing.JTextField tfidanggota1;
    private javax.swing.JTextField tfidbuku;
    private javax.swing.JTextField tfidpeminjaman;
    private javax.swing.JTextField tfjudul;
    private com.toedter.calendar.JDateChooser tglkembali;
    private com.toedter.calendar.JDateChooser tglpinjam;
    // End of variables declaration//GEN-END:variables
}
