import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class PetFrame extends javax.swing.JFrame {

    public PetFrame() {
        initComponents();
    }

    private void showPet(String petName) {

   

    ImageIcon icon = new ImageIcon(
            getClass().getResource("/images/" + petName + ".png")
    );

    lblImage.setIcon(icon);

    JOptionPane.showMessageDialog(
            this,
            "You selected " + petName.toUpperCase()
    );
}
    

   public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(() -> {
        new PetFrame().setVisible(true);
    });

}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        lblImage = new javax.swing.JLabel();
        RdoBird = new javax.swing.JRadioButton();
        RdoCat = new javax.swing.JRadioButton();
        RdoRabbit = new javax.swing.JRadioButton();
        RdoDog = new javax.swing.JRadioButton();
        RdoPig = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblImage.setText("images");

        buttonGroup1.add(RdoBird);
        RdoBird.setText("bird");
        RdoBird.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoBirdActionPerformed(evt);
            }
        });

        buttonGroup1.add(RdoCat);
        RdoCat.setText("cat");
        RdoCat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoCatActionPerformed(evt);
            }
        });

        buttonGroup1.add(RdoRabbit);
        RdoRabbit.setText("rabbit");
        RdoRabbit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoRabbitActionPerformed(evt);
            }
        });

        buttonGroup1.add(RdoDog);
        RdoDog.setText("dog");
        RdoDog.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoDogActionPerformed(evt);
            }
        });

        buttonGroup1.add(RdoPig);
        RdoPig.setText("Pig");
        RdoPig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoPigActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(RdoPig)
                        .addGap(68, 68, 68))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(RdoRabbit)
                            .addComponent(RdoCat)
                            .addComponent(RdoBird)
                            .addComponent(RdoDog))
                        .addGap(54, 54, 54)))
                .addComponent(lblImage, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(235, 235, 235))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(RdoBird)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RdoCat)
                        .addGap(12, 12, 12)
                        .addComponent(RdoRabbit)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RdoDog)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RdoPig))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(lblImage, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        lblImage.getAccessibleContext().setAccessibleName("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void RdoBirdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoBirdActionPerformed
        showPet("bird");
    }//GEN-LAST:event_RdoBirdActionPerformed

    private void RdoCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoCatActionPerformed
        showPet("cat");
    }//GEN-LAST:event_RdoCatActionPerformed

    private void RdoRabbitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoRabbitActionPerformed
        showPet("rabbit");
    }//GEN-LAST:event_RdoRabbitActionPerformed

    private void RdoDogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoDogActionPerformed
       showPet("dog");
    }//GEN-LAST:event_RdoDogActionPerformed

    private void RdoPigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoPigActionPerformed
        showPet("pig");
    }//GEN-LAST:event_RdoPigActionPerformed

    /**
     * @param args the command line arguments
     */
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton RdoBird;
    private javax.swing.JRadioButton RdoCat;
    private javax.swing.JRadioButton RdoDog;
    private javax.swing.JRadioButton RdoPig;
    private javax.swing.JRadioButton RdoRabbit;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel lblImage;
    // End of variables declaration//GEN-END:variables
}
