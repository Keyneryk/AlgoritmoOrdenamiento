import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Ordenamiento extends JFrame {

    private JTable tblDatos;
    private JButton btnOrdenar;
    private JComboBox<String> cmbCriterio;
    private JLabel lblTitulo;

    public Ordenamiento() {

        setTitle("AlgoritmosOrdenamiento");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

      

        JPanel panelSuperior = new JPanel();

        panelSuperior.setBackground(new Color(25, 25, 25));

        lblTitulo = new JLabel("NOMBRE - DOCUMENTO");

        lblTitulo.setForeground(Color.WHITE);

        lblTitulo.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        30));

        panelSuperior.add(lblTitulo);

        add(panelSuperior, BorderLayout.NORTH);

        tblDatos = new JTable();

        tblDatos.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        16));

        tblDatos.setRowHeight(30);

        tblDatos.getTableHeader().setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        18));

        JScrollPane scroll =
                new JScrollPane(tblDatos);

        scroll.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        add(scroll, BorderLayout.CENTER);


        JPanel panelIzquierdo = new JPanel();

        panelIzquierdo.setLayout(
                new GridLayout(26, 1));

        for(char letra = 'A';
            letra <= 'Z';
            letra++) {

            JLabel lbl =
                    new JLabel(
                            String.valueOf(letra));

            lbl.setHorizontalAlignment(
                    SwingConstants.CENTER);

            lbl.setFont(
                    new Font("Arial",
                            Font.BOLD,
                            16));

            panelIzquierdo.add(lbl);
        }

        add(panelIzquierdo, BorderLayout.WEST);

        JPanel panelInferior = new JPanel();

        cmbCriterio = new JComboBox<>();

        cmbCriterio.addItem(
                "Nombre -> Documento");

        cmbCriterio.addItem(
                "Documento -> Nombre");

        cmbCriterio.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        15));

        btnOrdenar =
                new JButton("Ordenar Inserción");

        btnOrdenar.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16));

        panelInferior.add(cmbCriterio);
        panelInferior.add(btnOrdenar);

        add(panelInferior, BorderLayout.SOUTH);

    
        Documento.documentos = new Documento[]{

                new Documento("Alvarez","Gomez","Juan","CC"),
                new Documento("Benitez","Torres","Ana","TI"),
                new Documento("Castro","Mora","Carlos","CC"),
                new Documento("Diaz","Perez","Laura","CE"),
                new Documento("Escobar","Lopez","Mario","CC"),
                new Documento("Fernandez","Ruiz","Luisa","TI"),
                new Documento("Garcia","Soto","Andres","CC"),
                new Documento("Herrera","Vega","Paula","CE"),
                new Documento("Ibarra","Gil","Pedro","CC"),
                new Documento("Jimenez","Rios","Valentina","TI"),
                new Documento("Keller","Silva","David","CC"),
                new Documento("Lopez","Mendoza","Sara","CE"),
                new Documento("Martinez","Castillo","Jorge","CC"),
                new Documento("Navarro","Ortiz","Camila","TI"),
                new Documento("Ortega","Pineda","Daniel","CC"),
                new Documento("Perez","Luna","Tatiana","CE"),
                new Documento("Quintero","Ramos","Kevin","CC"),
                new Documento("Ramirez","Suarez","Nicole","TI"),
                new Documento("Sanchez","Moreno","Miguel","CC"),
                new Documento("Torres","Guzman","Juliana","CE"),
                new Documento("Uribe","Herrera","Sebastian","CC"),
                new Documento("Valencia","Acosta","Andrea","TI"),
                new Documento("Wilson","Diaz","Cristian","CC"),
                new Documento("Ximenez","Vargas","Karen","CE"),
                new Documento("Yanez","Pardo","Felipe","CC"),
                new Documento("Zuluaga","Cortes","Melissa","TI"),
                new Documento("Arango","Mendez","Samuel","CC"),
                new Documento("Bustos","Navarro","Laura","CE"),
                new Documento("Cruz","Quintero","Daniela","TI"),
                new Documento("Duque","Restrepo","Mateo","CC"),
                new Documento("Espitia","Salazar","Maria","CE"),
                new Documento("Franco","Tellez","Santiago","CC"),
                new Documento("Giraldo","Urrego","Valeria","TI"),
                new Documento("Hoyos","Villada","Jose","CC"),
                new Documento("Isaza","Zapata","Luisa","CE"),
                new Documento("Jaimes","Ardila","Julian","CC"),
                new Documento("Lemos","Bermudez","Natalia","TI"),
                new Documento("Mejia","Cardona","Oscar","CC"),
                new Documento("Naranjo","Delgado","Carolina","CE"),
                new Documento("Ocampo","Escobar","Ricardo","CC"),
                new Documento("Pardo","Fonseca","Isabella","TI"),
                new Documento("Quiroga","Gallego","Martin","CC"),
                new Documento("Rincon","Henao","Sofia","CE"),
                new Documento("Salas","Jaramillo","Diego","CC"),
                new Documento("Tamayo","Londoño","Paola","TI"),
                new Documento("Ulloa","Marin","Esteban","CC"),
                new Documento("Vargas","Nieto","Gabriela","CE"),
                new Documento("Wills","Orozco","Juan","CC"),
                new Documento("Zamora","Parra","Alejandra","TI")
        };

        mostrarDatos();

        
        btnOrdenar.addActionListener(e -> {

            int criterio =
                    cmbCriterio.getSelectedIndex();

            Documento.ordenarInsercion(criterio);

            mostrarDatos();
        });
    }

   

    private void mostrarDatos() {

        String[] columnas = {

                "Nombre Completo",
                "Tipo Documento"
        };

        String[][] datos =
                new String[Documento.documentos.length][2];

        for(int i = 0;
            i < Documento.documentos.length;
            i++) {

            datos[i][0] =
                    Documento.documentos[i]
                    .getNombreCompleto();

            datos[i][1] =
                    Documento.documentos[i]
                    .getTipoDocumento();
        }

        tblDatos.setModel(

                new DefaultTableModel(
                        datos,
                        columnas));
    }

    

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Ordenamiento()
                    .setVisible(true);
        });
    }
}