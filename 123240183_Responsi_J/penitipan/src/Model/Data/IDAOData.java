/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Data;
import java.util.List;

/**
 *
 * @author Lab Informatika
 */
public interface IDAOData {
    public void insert(ModelData data);
    public void update(ModelData data);
    public void delete(int id);
    public List<ModelData> getAll();
}
