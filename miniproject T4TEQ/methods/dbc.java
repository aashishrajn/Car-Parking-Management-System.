package methods;
import java.sql.*;

public class dbc {
    static Connection con;
    static PreparedStatement psmt;

    private final String url = "jdbc:mysql://localhost:3306/car_management";
    private final String user = "root";
    private final String password = "Gwakoyu99910";

    public void connect(){
        try{
            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database successfully.");
        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void add(String t_no, String vno, String owner_name, String ph_no, String date, String time) {
        try{
            String sql = "insert into list (t_no, vno, owner_name, ph_no, date, time) values (?, ?, ?, ?, ?, ?)";
            psmt = con.prepareStatement(sql);

            psmt.setString(1, t_no);
            psmt.setString(2, vno);
            psmt.setString(3, owner_name);
            psmt.setString(4, ph_no);
            psmt.setString(5, date);
            psmt.setString(6, time);

            int rows = psmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle added successfully.");
            } else {
                System.out.println("Failed to add vehicle.");
            }

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void delete(String t_no) {
        try{
            String sql = "delete from list where t_no=?";
            psmt = con.prepareStatement(sql);
            psmt.setString(1, t_no);

            int rows = psmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Vehicle deleted successfully.");
            } else {
                System.out.println("Failed to delete vehicle.");
            }

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void update(String t_no, String vno, String owner_name, String ph_no_upd, String date, String time) {
        try{
            String sql = "update list set vno=?, owner_name=?, ph_no=?, date=?, time=? where t_no=?";
            psmt = con.prepareStatement(sql);

            psmt.setString(1, vno);
            psmt.setString(2, owner_name);
            psmt.setString(3, ph_no_upd);
            psmt.setString(4, date);
            psmt.setString(5, time);
            psmt.setString(6, t_no);

            int rows = psmt.executeUpdate();

            if (rows == 0) {
                System.out.println("Ticket not found for update");
            } else {
                System.out.println("Vehicle updated successfully.");
            }

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void details_from_ticket(String t_no) {
        try{
            String sql = "select * from list where t_no=?";
            psmt = con.prepareStatement(sql);
            psmt.setString(1, t_no);

            ResultSet rs = psmt.executeQuery();

            if(rs.next()){ // 💡 better than while since t_no is unique

                System.out.println("Ticket Number: " + rs.getString("t_no"));
                System.out.println("Vehicle Number: " + rs.getString("vno"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Phone Number: " + rs.getString("ph_no"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));

            } else {
                System.out.println("No record found for ticket: " + t_no);
            }

            rs.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void search_by_vehicle_number(String vno) {
        try{
            String sql = "select * from list where vno=?";
            psmt = con.prepareStatement(sql);
            psmt.setString(1, vno);

            ResultSet rs = psmt.executeQuery();

            if(rs.next()){
                System.out.println("Ticket Number: " + rs.getString("t_no"));
                System.out.println("Vehicle Number: " + rs.getString("vno"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Phone Number: " + rs.getString("ph_no"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));
                System.out.println("---------------------------");
            } else {
                System.out.println("No record found for vehicle number: " + vno);
            }

            rs.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void displayAll() {
        try{
            String sql = "select * from list";
            psmt = con.prepareStatement(sql);

            ResultSet rs = psmt.executeQuery();

            boolean hasRecords = false;
            while(rs.next()){
                hasRecords = true;
                System.out.println("Ticket Number: " + rs.getString("t_no"));
                System.out.println("Vehicle Number: " + rs.getString("vno"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Phone Number: " + rs.getString("ph_no"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));
                System.out.println("---------------------------");
            }

            if (!hasRecords) {
                System.out.println("No records found.");
            }

            rs.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void search_by_phone_number(String ph_no) {
        try{
            String sql = "select * from list where ph_no=?";
            psmt = con.prepareStatement(sql);
            psmt.setString(1, ph_no);

            ResultSet rs = psmt.executeQuery();

            if(rs.next()){
                System.out.println("Ticket Number: " + rs.getString("t_no"));
                System.out.println("Vehicle Number: " + rs.getString("vno"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Phone Number: " + rs.getString("ph_no"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));
                System.out.println("---------------------------");
            } else {
                System.out.println("No record found for phone number: " + ph_no);
            }

            rs.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void search_by_name(String owner_name) {
        try{
            String sql = "select * from list where owner_name=?";
            psmt = con.prepareStatement(sql);
            psmt.setString(1, owner_name);

            ResultSet rs = psmt.executeQuery();

            if(rs.next()){
                System.out.println("Ticket Number: " + rs.getString("t_no"));
                System.out.println("Vehicle Number: " + rs.getString("vno"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Phone Number: " + rs.getString("ph_no"));
                System.out.println("Date: " + rs.getString("date"));
                System.out.println("Time: " + rs.getString("time"));
                System.out.println("---------------------------");
            } else {
                System.out.println("No record found for owner name: " + owner_name);
            }

            rs.close();

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }

    public void close() {
        try{
            if(psmt != null) psmt.close();
            if(con != null) con.close();

            System.out.println("Database connection closed");

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}