//1.Import Package
import java.sql.*;
public class student {
    public static void main(String[]args) throws SQLException{
        //2.load and register the drive(this will be installed in the new version)
        //class.forName("com.mysql.ci.jdbc.Driver");
        //3.Establish the connection
        String url="jdbc:mysql://localhost:3306/student";
        String user_name="root";
        String password="Lisy2005";
        Connection con=DriverManager.getConnection(url,user_name,password);
        System.out.println("MYSQL is Connected Successfully");
        // 4. statement
        //Statement st=con.createStatement();
       // String sql="update class1 set name='melwin' where mark=80";
        //int ans=st.executeUpdate(sql);
        //System.out.println(ans+" row's affected";
//        ResultSet rs= st.executeQuery(sql);
//        while(rs.next()) {
//            System.out.println(rs.getInt(1) +
//                    " " + rs.getString(2) + " " + rs.getInt(3));
//        }
        //create a table
        Statement st=con.createStatement();
        String sql="insert into class4(roll_no,Tname) values (116021,'lisy'),(116032,'jeeva')";
        st.executeUpdate(sql);
        System.out.println("created successfully");


//        int roll_no=3;
//        String Tname="Team-3";
//        String sql="insert into class3 values(?,?)";
//        PreparedStatement st=con.prepareStatement(sql);
//        st.setInt(1,roll_no);
//        st.setString(2,Tname);
//        int ans=st.executeUpdate();
//        System.out.println(ans+" row's affected");
        con.close();
    }
}