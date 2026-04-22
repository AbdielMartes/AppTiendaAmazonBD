package tiendaamazon.vistas;

import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import tiendaamazon.dao.ArticuloDAO;
import tiendaamazon.dto.ArticuloDTO;
/**
 *
 * @author habdi
 */
public class listarArticulo extends javax.swing.JInternalFrame {

    ArticuloDTO dt = new ArticuloDTO();
    ArticuloDAO dao = new ArticuloDAO();

    public listarArticulo() {
        initComponents();
        LlenarListado(); 
    }

    private void LlenarListado() {
        String[] columnas = {"Id", "Nombre", "Descripción", "Precio", "Existencias","Actualizar","Eliminar"};
        List lista;
        int fila = -1;

        try {
            lista = dao.listarCompleto();
            Object[][] data = new Object[lista.size()][7];
            
            Iterator it = lista.iterator();
            while (it.hasNext()) {
                dt = (ArticuloDTO) it.next();
                fila++;
                data[fila][0] = dt.getIdarticulo();
                data[fila][1] = dt.getNombre();
                data[fila][2] = dt.getDescripcion();
                data[fila][3] = dt.getPrecio();
                data[fila][4] = dt.getExistencias();
                data[fila][5] = "Actualizar";
                data[fila][6] = "Eliminar";
                
            }
            tablaListaArticulo.setModel(new javax.swing.table.DefaultTableModel(data, columnas));
            
        } catch (Exception e) {
            Logger.getLogger(listarArticulo.class.getName()).log(Level.SEVERE, null, e);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaListaArticulo = new javax.swing.JTable();
        btnSalir = new javax.swing.JButton();

        jLabel1.setText("Lista de Articulos");

        tablaListaArticulo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Precio", "Existencias"
            }
        ));
        tablaListaArticulo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablaListaArticuloMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablaListaArticulo);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(290, 290, 290)
                        .addComponent(btnSalir)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnSalir)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        setVisible(false);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void tablaListaArticuloMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaListaArticuloMouseClicked
        // TODO add your handling code here:
        dt.setIdarticulo(Integer.parseInt(tablaListaArticulo.getValueAt(tablaListaArticulo.getSelectedRow(), 0).toString()));
        dt.setNombre(tablaListaArticulo.getValueAt(tablaListaArticulo.getSelectedRow(),1).toString());
        dt.setDescripcion(tablaListaArticulo.getValueAt(tablaListaArticulo.getSelectedRow(), 2).toString());
        dt.setPrecio(Double.parseDouble(tablaListaArticulo.getValueAt(tablaListaArticulo.getSelectedRow(), 3).toString()));
        dt.setExistencias(Integer.parseInt(tablaListaArticulo.getValueAt(tablaListaArticulo.getSelectedRow(), 4).toString()));
        
        //Actualizar
        if(tablaListaArticulo.getSelectedColumn() == 5){
            if(JOptionPane.showConfirmDialog(this,"Desea actualizar los datos del producto seleccionado",
                    "Actualizar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try{
                    dao.actualizar(dt);
                    LlenarListado();
                }catch(Exception e){
                    Logger.getLogger(listarArticulo.class.getName()).log(Level.SEVERE,null,e);
                }
            }
        }
        
        //Eliminar
        if(tablaListaArticulo.getSelectedColumn() == 6 ){
            if(JOptionPane.showConfirmDialog(this,"Desea eliminar el producto seleccionado",
                    "Eliminar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                try{
                    dao.eliminar(dt);
                    LlenarListado();
                }catch(Exception e){
                    Logger.getLogger(listarArticulo.class.getName()).log(Level.SEVERE, null, e);
                }
            }
        }
    }//GEN-LAST:event_tablaListaArticuloMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaListaArticulo;
    // End of variables declaration//GEN-END:variables
}
