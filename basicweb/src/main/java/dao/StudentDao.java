package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


import model.Student;

public class StudentDao {
	private static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Students_Details",
                "root",
                "Dharshan@2004"
        );
    }
	
	public static int insertStudent(Student s) throws Exception {
		Integer id=null;
		 int status =0;
		 Connection con=null;
		
		 try{
				//Students table
			 	 con=getConnection();
				con.setAutoCommit(false);// start transaction
				String Query1="insert into Students(name,date_of_birth,Blood_group,gender,rollno) values(?,?,?,?,?)";
				 PreparedStatement stmt=con.prepareStatement(Query1,PreparedStatement.RETURN_GENERATED_KEYS);
				stmt.setString(1,s.getName());
				stmt.setString(2,s.getDateOfBirth());
				stmt.setString(3,s.getBloodGroup());
				stmt.setString(4, s.getGender());
				stmt.setInt(5,s.getRollNum());
				status=stmt.executeUpdate();
				ResultSet rs = stmt.getGeneratedKeys();
		        if (rs.next()) {
		            id = rs.getInt(1); 
		            
		        }	
				//Contacts Table
				Query1="insert into Contact(Stud_Id,Email,Phone,address) values(?,?,?,?)";
				if(id!=null) {
				stmt=con.prepareStatement(Query1);
				}
				stmt.setInt(1,id);
				stmt.setString(2,s.getEmail());
				stmt.setString(3,s.getPhone());
				stmt.setString(4,s.getAddress());
				status=stmt.executeUpdate();
				
				con.commit();
				System.out.println("All Record Added Successfully");
		
	}catch(SQLException e) {
		con.rollback();
	
		e.printStackTrace();
	}
	finally {
		con.setAutoCommit(true);
		con.close();
	}
		 return status;
		 

		
	}
	public static ArrayList selectStudent() throws Exception {
		Connection con=null;
		ArrayList<Student> ls=new ArrayList<>();
		try {
			con=getConnection();
			con.setAutoCommit(false);
			String Query="select s.Stud_Id,s.name,s.rollno ,s.date_of_birth ,s.Blood_group,s.gender,c.Email,c.Phone,c.address from Students s inner join Contact c on s.Stud_Id=c.Stud_Id ";
			PreparedStatement stmt=con.prepareStatement(Query);
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next()) {
				Student stu=new Student();
				stu.setStudId(rs.getInt("Stud_Id"));
				stu.setName(rs.getString("name"));
				stu.setDateOfBirth(rs.getString("date_of_birth"));
				stu.setBloodGroup("Blood_group");
				stu.setGender(rs.getString("gender"));
				stu.setRollNum(rs.getInt("rollno"));
				stu.setPhone(rs.getString("Phone"));
				stu.setEmail(rs.getString("Email"));
				stu.setAddress(rs.getString("address"));
				ls.add(stu);
			}
			
		}catch(Exception e) {
			con.rollback();
			throw e;
			
		}
		finally {
			con.close();
		}
		return ls;
		
		
	}

}
