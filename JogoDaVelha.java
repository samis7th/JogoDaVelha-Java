import javax.swing.*;

public class JogoDaVelha extends javax.swing.JFrame {

    private String[][] posvetor = new String[3][3];
    private boolean joga = true, jogb = true;
    private int contpos = 0;
    private int op;
    private String linha1, linha2, linha3, coluna1, coluna2, coluna3, diagonal1, diagonal2;

 
    private int placarX = 0;
    private int placarO = 0;
    private int empates = 0;

   
    private javax.swing.JButton btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btnreiniciar;
    private javax.swing.JTextField txtvisor;
    private javax.swing.JLabel lblPlacar;
    private javax.swing.JPanel jPanel1;

    public JogoDaVelha() {
        initComponents();
        Limpaposicoes();
        AtualizaPlacar();
    }

    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        btn4 = new javax.swing.JButton();
        btn5 = new javax.swing.JButton();
        btn6 = new javax.swing.JButton();
        btn7 = new javax.swing.JButton();
        btn8 = new javax.swing.JButton();
        btn9 = new javax.swing.JButton();
        btnreiniciar = new javax.swing.JButton();
        txtvisor = new javax.swing.JTextField();
        lblPlacar = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Jogo da Velha");

      
        btn1.addActionListener(evt -> btn1ActionPerformed(evt));
        btn2.addActionListener(evt -> btn2ActionPerformed(evt));
        btn3.addActionListener(evt -> btn3ActionPerformed(evt));
        btn4.addActionListener(evt -> btn4ActionPerformed(evt));
        btn5.addActionListener(evt -> btn5ActionPerformed(evt));
        btn6.addActionListener(evt -> btn6ActionPerformed(evt));
        btn7.addActionListener(evt -> btn7ActionPerformed(evt));
        btn8.addActionListener(evt -> btn8ActionPerformed(evt));
        btn9.addActionListener(evt -> btn9ActionPerformed(evt));
        btnreiniciar.setText("Reiniciar");
        btnreiniciar.addActionListener(evt -> btnreiniciarActionPerformed(evt));

        txtvisor.setEditable(false);
        txtvisor.setHorizontalAlignment(JTextField.CENTER);

        lblPlacar.setFont(new java.awt.Font("Dialog", 1, 24));
        lblPlacar.setHorizontalAlignment(SwingConstants.CENTER);
        lblPlacar.setText("Placar - X: 0 | O: 0 | Empates: 0");

      
        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);

      
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addComponent(btn1, 70, 70, 70)
                    .addComponent(btn2, 70, 70, 70)
                    .addComponent(btn3, 70, 70, 70))
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addComponent(btn4, 70, 70, 70)
                    .addComponent(btn5, 70, 70, 70)
                    .addComponent(btn6, 70, 70, 70))
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addComponent(btn7, 70, 70, 70)
                    .addComponent(btn8, 70, 70, 70)
                    .addComponent(btn9, 70, 70, 70))
                .addComponent(txtvisor, 210, 210, 210)
                .addComponent(lblPlacar, 210, 210, 210)
                .addComponent(btnreiniciar, 210, 210, 210)
        );

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn1, 70, 70, 70)
                    .addComponent(btn2, 70, 70, 70)
                    .addComponent(btn3, 70, 70, 70))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn4, 70, 70, 70)
                    .addComponent(btn5, 70, 70, 70)
                    .addComponent(btn6, 70, 70, 70))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn7, 70, 70, 70)
                    .addComponent(btn8, 70, 70, 70)
                    .addComponent(btn9, 70, 70, 70))
                .addComponent(txtvisor, 40, 40, 40)
                .addComponent(lblPlacar, 40, 40, 40)
                .addComponent(btnreiniciar, 40, 40, 40)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }

    public void Limpaposicoes() {
        for (int i = 0; i < 3; i++) {
            for (int k = 0; k < 3; k++) {
                posvetor[i][k] = "";
            }
        }
        contpos = 0;
    }

    public void DesativaB() {
        btn1.setEnabled(false);
        btn2.setEnabled(false);
        btn3.setEnabled(false);
        btn4.setEnabled(false);
        btn5.setEnabled(false);
        btn6.setEnabled(false);
        btn7.setEnabled(false);
        btn8.setEnabled(false);
        btn9.setEnabled(false);
    }

    public void Verificapos() {
        contpos = 0;
        for (int i = 0; i < 3; i++) {
            for (int k = 0; k < 3; k++) {
                if ("x".equals(posvetor[i][k]) || "o".equals(posvetor[i][k])) {
                    contpos++;
                }
            }
        }
    }

    public void VertificaVencedor() {
        linha1 = posvetor[0][0] + posvetor[0][1] + posvetor[0][2];
        linha2 = posvetor[1][0] + posvetor[1][1] + posvetor[1][2];
        linha3 = posvetor[2][0] + posvetor[2][1] + posvetor[2][2];

        coluna1 = posvetor[0][0] + posvetor[1][0] + posvetor[2][0];
        coluna2 = posvetor[0][1] + posvetor[1][1] + posvetor[2][1];
        coluna3 = posvetor[0][2] + posvetor[1][2] + posvetor[2][2];

        diagonal1 = posvetor[0][0] + posvetor[1][1] + posvetor[2][2];
        diagonal2 = posvetor[0][2] + posvetor[1][1] + posvetor[2][0];

        if (linha1.equals("xxx") || linha2.equals("xxx") || linha3.equals("xxx") || coluna1.equals("xxx") || coluna2.equals("xxx") || coluna3.equals("xxx") || diagonal1.equals("xxx") || diagonal2.equals("xxx")) {
            txtvisor.setText("O vencedor é o Jogador X");
            placarX++;
            AtualizaPlacar();
            DesativaB();
        } else if (linha1.equals("ooo") || linha2.equals("ooo") || linha3.equals("ooo") || coluna1.equals("ooo") || coluna2.equals("ooo") || coluna3.equals("ooo") || diagonal1.equals("ooo") || diagonal2.equals("ooo")) {
            txtvisor.setText("O vencedor é o Jogador O");
            placarO++;
            AtualizaPlacar();
            DesativaB();
        } else if (contpos == 9) {
            txtvisor.setText("Não Houve Vencedor");
            empates++;
            AtualizaPlacar();
        }
    }

    public void AtualizaPlacar() {
        lblPlacar.setText("Placar - X: " + placarX + " | O: " + placarO + " | Empates: " + empates);
    }

    private void verificaJogadordavez() {
        if (joga) {
            op = 1; // X
        } else {
            op = 2; // O
        }
        joga = !joga;
    }

    private void btn1ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn1.setText("X");
            posvetor[0][0] = "x";
        } else {
            btn1.setText("O");
            posvetor[0][0] = "o";
        }
        btn1.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn2ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn2.setText("X");
            posvetor[0][1] = "x";
        } else {
            btn2.setText("O");
            posvetor[0][1] = "o";
        }
        btn2.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn3ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn3.setText("X");
            posvetor[0][2] = "x";
        } else {
            btn3.setText("O");
            posvetor[0][2] = "o";
        }
        btn3.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn4ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn4.setText("X");
            posvetor[1][0] = "x";
        } else {
            btn4.setText("O");
            posvetor[1][0] = "o";
        }
        btn4.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn5ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn5.setText("X");
            posvetor[1][1] = "x";
        } else {
            btn5.setText("O");
            posvetor[1][1] = "o";
        }
        btn5.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn6ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn6.setText("X");
            posvetor[1][2] = "x";
        } else {
            btn6.setText("O");
            posvetor[1][2] = "o";
        }
        btn6.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn7ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn7.setText("X");
            posvetor[2][0] = "x";
        } else {
            btn7.setText("O");
            posvetor[2][0] = "o";
        }
        btn7.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn8ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn8.setText("X");
            posvetor[2][1] = "x";
        } else {
            btn8.setText("O");
            posvetor[2][1] = "o";
        }
        btn8.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btn9ActionPerformed(java.awt.event.ActionEvent evt) {
        verificaJogadordavez();
        if (op == 1) {
            btn9.setText("X");
            posvetor[2][2] = "x";
        } else {
            btn9.setText("O");
            posvetor[2][2] = "o";
        }
        btn9.setEnabled(false);
        Verificapos();
        VertificaVencedor();
    }

    private void btnreiniciarActionPerformed(java.awt.event.ActionEvent evt) {
        btn1.setText("");
        btn1.setEnabled(true);
        btn2.setText("");
        btn2.setEnabled(true);
        btn3.setText("");
        btn3.setEnabled(true);
        btn4.setText("");
        btn4.setEnabled(true);
        btn5.setText("");
        btn5.setEnabled(true);
        btn6.setText("");
        btn6.setEnabled(true);
        btn7.setText("");
        btn7.setEnabled(true);
        btn8.setText("");
        btn8.setEnabled(true);
        btn9.setText("");
        btn9.setEnabled(true);
        Limpaposicoes();
        txtvisor.setText("");
        joga = true;
        jogb = true;
       
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new JogoDaVelha().setVisible(true));
    }
}
