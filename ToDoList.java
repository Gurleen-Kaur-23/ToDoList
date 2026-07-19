/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package todolist;
import java.sql.*;

/**
 *
 * @author Gurleen Kaur
 */
public class ToDoList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Connection createConnection= DBConnection.createConnection();
        ToDo_List obj=new ToDo_List();
        obj.setVisible(true);
    }
    
}
