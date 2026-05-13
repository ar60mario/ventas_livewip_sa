package ar.com.gmeventas.frame;

import ar.com.gmeventas.entities.ConfiguracionTop;
import ar.com.gmeventas.main.MainFrame;
import ar.com.gmeventas.services.ConfiguracionTopService;
import java.text.DecimalFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ModificarConfiguracionTopFrame extends javax.swing.JFrame {

    private DecimalFormat df = new DecimalFormat("#0.00");
    private ConfiguracionTop ct = null;

    public ModificarConfiguracionTopFrame() {
        initComponents();
        mostrarMaximo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        maximoTxt = new javax.swing.JTextField();
        grabarBtn = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        minimoTxt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        multiploTxt = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        importePorDefectoParaFacturarTxt = new javax.swing.JTextField();

        jLabel3.setText("jLabel3");

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("CONFIGURACION");

        jLabel1.setText("Importe Rango Máximo:");

        maximoTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        maximoTxt.setText("IMPORTE MAX");

        grabarBtn.setText("Grabar");
        grabarBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grabarBtnActionPerformed(evt);
            }
        });

        jButton2.setText("Volver");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel2.setText("Importe Rango Mínimo:");

        minimoTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        minimoTxt.setText("IMPORTE MINIMO");

        jLabel4.setText("Múltiplo:");

        multiploTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        multiploTxt.setText("MULTIPLO");

        jLabel5.setText("Importe Total Para Facturar Por Defecto:");

        importePorDefectoParaFacturarTxt.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        importePorDefectoParaFacturarTxt.setText("IMP POR DEF FC");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(grabarBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 252, Short.MAX_VALUE)
                        .addComponent(jButton2))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(importePorDefectoParaFacturarTxt)
                            .addComponent(multiploTxt)
                            .addComponent(maximoTxt, javax.swing.GroupLayout.DEFAULT_SIZE, 143, Short.MAX_VALUE)
                            .addComponent(minimoTxt))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(minimoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(maximoTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(multiploTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(importePorDefectoParaFacturarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 51, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(grabarBtn)
                    .addComponent(jButton2))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void grabarBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grabarBtnActionPerformed
        grabar();
    }//GEN-LAST:event_grabarBtnActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        volver();
    }//GEN-LAST:event_jButton2ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ModificarConfiguracionTopFrame().setVisible(true);
            }
        });
    }

    private void mostrarMaximo() {
        getContentPane().setBackground(new java.awt.Color(100, 100, 255));
        this.setLocationRelativeTo(null);
        ct = null;
        try {
            ct = new ConfiguracionTopService().getConfigTopById(1);
        } catch (Exception ex) {
            Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
        maximoTxt.setText(df.format(ct.getImporteMaximo()));
        minimoTxt.setText(df.format(ct.getImporteMinimo()));
        if (ct.getImporteMaximoPanificados() != null) {
//        maximoPanTxt.setText(df.format(ct.getImporteMaximoPanificados()));
        } else {
//            maximoPanTxt.setText("0,00");
        }
        if (ct.getMultiplo() != null) {
            multiploTxt.setText(ct.getMultiplo().toString());
        } else {
            multiploTxt.setText("0");
        }
        if (ct.getImporteTotalPorDefectoParaFacturar() != null) {
            importePorDefectoParaFacturarTxt.setText(df.format(ct.getImporteTotalPorDefectoParaFacturar()));
        } else {
            importePorDefectoParaFacturarTxt.setText("0.00");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton grabarBtn;
    private javax.swing.JTextField importePorDefectoParaFacturarTxt;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField maximoTxt;
    private javax.swing.JTextField minimoTxt;
    private javax.swing.JTextField multiploTxt;
    // End of variables declaration//GEN-END:variables

    private void grabar() {
        if (validar()) {
            Double importe = Double.valueOf(maximoTxt.getText().replace(",", "."));
            Double importeMin = Double.valueOf((minimoTxt.getText().replace(",", ".")));
            Integer multiplo = Integer.valueOf(multiploTxt.getText());
            Double importePorDefectoParaFacturar = Double.valueOf(importePorDefectoParaFacturarTxt.getText().replace(",", "."));

//        Double importe2 = Double.valueOf(maximoPanTxt.getText().replace(",", "."));
            ct.setImporteMaximo(importe);
            ct.setImporteMinimo(importeMin);
            ct.setMultiplo(multiplo);
            ct.setImporteTotalPorDefectoParaFacturar(importePorDefectoParaFacturar);
//        ct.setImporteMaximoPanificados(importe2);
            try {
                new ConfiguracionTopService().updateConfigTop(ct);
                JOptionPane.showMessageDialog(this, "IMPORTES ACTUALIZADOS");
                volver();
            } catch (Exception ex) {
                Logger.getLogger(ModificarConfiguracionTopFrame.class.getName()).log(Level.SEVERE, null, ex);
                return;
            }
        }
    }

    private void volver() {
        MainFrame mf = new MainFrame();
        mf.setVisible(true);
        this.dispose();
    }

    private boolean validar() {
        if (minimoTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 225 - IMPORTE MINIMO NO PUEDE ESTAR VACIO");
            minimoTxt.requestFocus();
            return false;
        }
        if (maximoTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 228 -IMPORTE MAXIMO NO PUEDE ESTAR VACIO");
            maximoTxt.requestFocus();
            return false;
        }
        if (multiploTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 232 -MULTIPLO NO PUEDE ESTAR VACIO");
            multiploTxt.requestFocus();
            return false;
        }
        if (importePorDefectoParaFacturarTxt.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ERROR Nro. 261 -IMPORTE PARA FACTURAR NO PUEDE ESTAR VACIO");
            importePorDefectoParaFacturarTxt.requestFocus();
            return false;
        }
        Double max = Double.valueOf(maximoTxt.getText().replace(",", "."));
        Double mul = Double.valueOf(multiploTxt.getText().replace(",", "."));
        if (mul < 0) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 232 -MULTIPLO DEBE SER 1, 10, 100 ...");
            minimoTxt.requestFocus();
            return false;
        }
        if (mul > max) {
            JOptionPane.showMessageDialog(this, "ERROR Nro. 232 -MULTIPLO NO PUEDE SER MAYOR QUE MAXIMO");
            maximoTxt.requestFocus();
            return false;
        }
        return true;
    }
}
