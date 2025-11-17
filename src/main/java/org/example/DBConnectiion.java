package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class DBConnectiion {

    public static void main() throws SQLException {
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn =
                    DriverManager.getConnection("jdbc:mysql://srv879.hstgr.io:3306/u271669641_stepUpjava?user=u271669641_stepUpAdmin&password=StepUp@123");

            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT * from final_player_list");
            conn.setAutoCommit(false);

            while(rs.next()){
                System.out.println(rs.getInt("id")+" ");
                System.out.println(rs.getString("name") +" ");
                System.out.println(rs.getString("mobile_number")+" ");

                conn.commit();
//sdkjfhskfhe
            }

            // Do something with the Connection


        } catch (SQLException ex) {
            // handle any errors
            conn.rollback();
            System.out.println("SQLException: " + ex.getMessage());
            System.out.println("SQLState: " + ex.getSQLState());
            System.out.println("VendorError: " + ex.getErrorCode());
        }
    }
}