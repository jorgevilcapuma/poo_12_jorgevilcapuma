package vallegrandeledu.pe.sistematrasporte.view;

import vallegrandeledu.pe.sistematrasporte.controller.VehiculoController;
import vallegrandeledu.pe.sistematrasporte.model.Vehicular;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.*;
import java.awt.*;

public class Vista extends JFrame {

    JComboBox<String> cbTipo;
    JTextField txtMarca, txtModelo, txtBuscar;
    JTable tabla;
    DefaultTableModel modelo;
    JLabel lblTotal;

    VehiculoController c = new VehiculoController();

    public Vista() {

        setTitle("🚗 Sistema Transporte");
        setSize(700,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 PANEL PRINCIPAL
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(240,242,245));
        add(panel);

        // 🔹 PANEL SUPERIOR (2 FILAS)
        JPanel top = new JPanel(new GridLayout(3,1));

        // FILA 1 (CAMPOS)
        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        fila1.setBackground(Color.WHITE);

        cbTipo = new JComboBox<>(new String[]{"Bus","Taxi","Moto"});
        txtMarca = new JTextField(10);
        txtModelo = new JTextField(10);

        fila1.add(new JLabel("Tipo:"));
        fila1.add(cbTipo);
        fila1.add(new JLabel("Marca:"));
        fila1.add(txtMarca);
        fila1.add(new JLabel("Modelo:"));
        fila1.add(txtModelo);

        // FILA 2 (CRUD)
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        fila2.setBackground(Color.WHITE);

        JButton btnAdd = new JButton("➕ Agregar");
        JButton btnEdit = new JButton("✏️ Editar");
        JButton btnDelete = new JButton("🗑 Eliminar");

        btnAdd.setBackground(new Color(40,167,69));
        btnAdd.setForeground(Color.WHITE);

        btnEdit.setBackground(new Color(0,123,255));
        btnEdit.setForeground(Color.WHITE);

        btnDelete.setBackground(new Color(220,53,69));
        btnDelete.setForeground(Color.WHITE);

        fila2.add(btnAdd);
        fila2.add(btnEdit);
        fila2.add(btnDelete);

        // FILA 3 (BUSCADOR)
        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.LEFT,10,10));
        fila3.setBackground(Color.WHITE);

        txtBuscar = new JTextField(15);
        JButton btnBuscar = new JButton("🔍 Buscar");

        fila3.add(new JLabel("Buscar Marca:"));
        fila3.add(txtBuscar);
        fila3.add(btnBuscar);

        top.add(fila1);
        top.add(fila2);
        top.add(fila3);

        panel.add(top, BorderLayout.NORTH);

        // 🔹 TABLA
        modelo = new DefaultTableModel(new String[]{"Tipo","Marca","Modelo"},0);
        tabla = new JTable(modelo);

        JScrollPane sp = new JScrollPane(tabla);
        panel.add(sp, BorderLayout.CENTER);

        // 🎨 ESTILO TABLA
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(new Color(33,37,41));
        header.setForeground(Color.WHITE);

        tabla.setRowHeight(28);

        tabla.setSelectionBackground(new Color(0,123,255));
        tabla.setSelectionForeground(Color.WHITE);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);

        for(int i=0;i<tabla.getColumnCount();i++){
            tabla.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        // 🔹 TOTAL
        lblTotal = new JLabel("Total: 0");
        panel.add(lblTotal, BorderLayout.SOUTH);

        // 🎮 EVENTOS

        btnAdd.addActionListener(e -> {
            c.agregar(new Vehicular(
                    cbTipo.getSelectedItem().toString(),
                    txtMarca.getText(),
                    txtModelo.getText()
            ));
            limpiar();
            actualizar();
        });

        btnDelete.addActionListener(e -> {
            int fila = tabla.getSelectedRow();

            if(fila == -1){
                JOptionPane.showMessageDialog(null,"Seleccione registro");
                return;
            }

            int op = JOptionPane.showConfirmDialog(null,"¿Eliminar?");
            if(op == JOptionPane.YES_OPTION){
                c.eliminar(fila);
                actualizar();
            }
        });

        btnEdit.addActionListener(e -> {
            int fila = tabla.getSelectedRow();

            if(fila == -1){
                JOptionPane.showMessageDialog(null,"Seleccione registro");
                return;
            }

            c.editar(fila, txtMarca.getText(), txtModelo.getText());
            limpiar();
            actualizar();
        });

        btnBuscar.addActionListener(e -> {
            modelo.setRowCount(0);

            for(Vehicular v: c.getLista()){
                if(v.getMarca().toLowerCase().contains(txtBuscar.getText().toLowerCase())){
                    modelo.addRow(new Object[]{
                            v.getTipo(),
                            v.getMarca(),
                            v.getModelo()
                    });
                }
            }
        });

        setVisible(true);
    }

    void actualizar(){
        modelo.setRowCount(0);

        for(Vehicular v: c.getLista()){
            modelo.addRow(new Object[]{
                    v.getTipo(),
                    v.getMarca(),
                    v.getModelo()
            });
        }

        lblTotal.setText("Total: " + c.getLista().size());
    }

    void limpiar(){
        txtMarca.setText("");
        txtModelo.setText("");
        txtBuscar.setText("");
    }
}