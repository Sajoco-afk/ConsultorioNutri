import java.util.ArrayList;

public class Consulta extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = 
            java.util.logging.Logger.getLogger(Consulta.class.getName());

  

    public Consulta() {
     this(null);
 }

 public Consulta(Agendamento telaAgendamento) {
     initComponents();
     this.telaAgendamento = telaAgendamento;
     carregarConsultas();
 }

  private ArrayList<Paciente> consultasDisponiveis;

    private Agendamento telaAgendamento;

     public void carregarConsultas() {

         consultasDisponiveis = new ArrayList<>();

         ArrayList<Paciente> todos = ArquivoPaciente.carregar();

         BoxPaciente.removeAllItems();

         for (Paciente p : todos) {

             if (!p.isConsultado()) {

                 consultasDisponiveis.add(p);

                 BoxPaciente.addItem(
                     p.getNome() + " - " + p.getData()
                 );
             }
         }
     }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        EscolhaPaciente = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        BoxPaciente = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 2, 24)); // NOI18N
        jLabel1.setText("Detalhes da Consulta");

        jCheckBox1.setFont(new java.awt.Font("Arial", 2, 18)); // NOI18N
        jCheckBox1.setText("Consulta Realizada");
        jCheckBox1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabel2.setFont(new java.awt.Font("Arial", 2, 18)); // NOI18N
        jLabel2.setText("Receita e observações:");

        jTextField1.setFont(new java.awt.Font("Arial", 2, 14)); // NOI18N
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jButton1.setFont(new java.awt.Font("Arial", 2, 18)); // NOI18N
        jButton1.setText("Finalizar");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(this::jButton1ActionPerformed);

        BoxPaciente.setFont(new java.awt.Font("Arial", 2, 18)); // NOI18N
        BoxPaciente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout EscolhaPacienteLayout = new javax.swing.GroupLayout(EscolhaPaciente);
        EscolhaPaciente.setLayout(EscolhaPacienteLayout);
        EscolhaPacienteLayout.setHorizontalGroup(
            EscolhaPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(EscolhaPacienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(EscolhaPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextField1)
                    .addGroup(EscolhaPacienteLayout.createSequentialGroup()
                        .addGroup(EscolhaPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jCheckBox1)
                            .addComponent(jLabel2)
                            .addComponent(jButton1))
                        .addGap(0, 240, Short.MAX_VALUE))
                    .addComponent(BoxPaciente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        EscolhaPacienteLayout.setVerticalGroup(
            EscolhaPacienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(EscolhaPacienteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(BoxPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jCheckBox1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1)
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(EscolhaPaciente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(EscolhaPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    int indice = BoxPaciente.getSelectedIndex();

    if (indice == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Selecione um paciente!"
        );
        return;
    }

    if (!jCheckBox1.isSelected()) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Marque Consulta Realizada!"
        );
        return;
    }

    Paciente selecionado = consultasDisponiveis.get(indice);

    ArrayList<Paciente> todos = ArquivoPaciente.carregar();

    boolean encontrado = false;

    for (Paciente p : todos) {
        if (p.getCpf().equals(selecionado.getCpf())) {
            p.setConsultado(true);
            p.setObservacoes(jTextField1.getText());
            encontrado = true;
            break;
        }
    }

    if (!encontrado) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Paciente não encontrado!"
        );
        return;
    }

    ArquivoPaciente.atualizarArquivo(todos);

    if (telaAgendamento != null) {
        telaAgendamento.carregarTabela();
    }

    javax.swing.JOptionPane.showMessageDialog(
        this, "Consulta finalizada com sucesso!"
    );

    dispose();
        
    }//GEN-LAST:event_jButton1ActionPerformed

   
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(() -> new Consulta().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> BoxPaciente;
    private javax.swing.JPanel EscolhaPaciente;
    private javax.swing.JButton jButton1;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
