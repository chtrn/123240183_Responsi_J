/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Data;
import Model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public class DAOData implements IDAOData{
    private Connection conn;
    public DAOData (){
        this.conn = Connector.Connect();
    }     
     
    @Override
    public void insert(ModelData data) {
        String sql = "INSERT INTO penitipan (nama_pemilik, nama_kucing, nomor_telepon, lama_penitipan, biaya values (?,?,?,?,?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, data.getNama_pemilik());
            ps.setString(2, data.getNama_kucing());
            ps.setString(3, data.getNomor_telepon());
            ps.setInt(4, data.getLama_penitipan());
            ps.setInt(5, data.getBiaya());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelData data) {
        String sql = "UPDATE penitipan SET nama_pemilik=? nama_kucing=?, nomor_telepon=?, lama_penitipan=?, biaya=? values WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, data.getNama_pemilik());
            ps.setString(2, data.getNama_kucing());
            ps.setString(3, data.getNomor_telepon());
            ps.setInt(4, data.getLama_penitipan());
            ps.setInt(5, data.getBiaya());
            ps.setInt(6, data.getId());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getLocalizedMessage());
        }
    }
    
    @Override
    public void delete(int id) {
        String sql = "DELETE FROM penitipan WHERE id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getLocalizedMessage());
        }
        
    }

    @Override
    public List<ModelData> getAll() {
        List<ModelData> list = new ArrayList<>();
        String sql = "SELECT * FROM penitipan";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                ModelData data = new ModelData();
                data.setId(rs.getInt("id"));
                data.setNama_pemilik(rs.getString("nama_pemilik"));
                data.setNama_kucing(rs.getString("nama_kucing"));
                data.setNomor_telepon(rs.getString("nomor_telepon"));
                data.setLama_penitipan(rs.getInt("lama_penitipan"));
                data.setBiaya(rs.getInt("biaya"));
                list.add(data);
            }
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getLocalizedMessage());
        }
        return list ;
    }
    
}
