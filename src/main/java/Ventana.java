import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel Numero1;
    private JTabbedPane tabbedPane1;
    private JSpinner spnCodigo;
    private JTextField txtTitulo;
    private JComboBox cboGenero;
    private JButton btnAgregar;
    private JList lstLista;
    private JList LstLista2;
    private JButton btnBuscarCalificacionDecendente;
    private JTextArea txtMostrar;
    private JTextField txtTituloBuscar;
    private JTextField txtCodigoBuscar;


    public Ventana() {
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().Numero1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
