/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package nealogin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author smith
 */
public class connectjava {
    public static Connection connectdb(){
        Connection con=null;
        try {
            con=DriverManager.getConnection("jdbc:derby://localhost:1527/Payroll", "adm", "adm");
            return con;
        } catch (SQLException ex) {
            Logger.getLogger(connectjava.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
}
