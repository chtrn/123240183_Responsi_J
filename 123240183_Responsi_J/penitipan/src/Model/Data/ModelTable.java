/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Data;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Lab Informatika
 */
public class ModelTable extends AbstractTableModel {
    private final String[] columnNames = {"nama_pemilik", "nama_kucing", "nomor_telepon", "lama_penitipan", "biaya"};
    private List<ModelData> data;
    
    public ModelTable(List<ModelData> data){
        this.data = data;
    }
    public void setData(List<ModelData> data) {
        this.data = data;
        fireTableDataChanged();
    }
    public ModelData getDataAt(int row){
        return data.get(row);
        
    }
    
    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }
    @Override
    public String getColumnName(int column){
        return columnNames[column];
    }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelData data = this.data.get(rowIndex);
        switch (columnIndex) {
            case 0: return data.getNama_pemilik();
            case 1: return data.getNama_kucing();
            case 2: return data.getNomor_telepon();
            case 3: return data.getLama_penitipan();
            case 4: return data.getBiaya();
             
            default:
                return null;
        }
    }
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex){
        return columnIndex != 4;
    }
    
}
