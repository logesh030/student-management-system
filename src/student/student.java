package student;
import java.util.*;
import java.sql.*;
public class student {
private Connection connection;
private Scanner scanner;
public student(Connection connection,Scanner scanner)
{
	this.connection=connection;
	this.scanner=scanner;
}
public boolean login(String email,String pin)
{
	String query="SELECT*FROM users WHERE email=? AND security_pin=?";
	try
	{
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setString(1, email);
		ps.setString(2, pin);
		ResultSet rs=ps.executeQuery();
		return rs.next();
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	return false;
}
public boolean emailexists(String email)
{
	String query="SELECT*FROM users WHERE email=?";
	try
	{
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setString(1, email);
		ResultSet rs=ps.executeQuery();
		return rs.next();
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	return false;
}
public void add_student()
{
	System.out.println("Enter the student name:");
	String name=scanner.nextLine();
	System.out.println("Enter the student age:");
	int age=scanner.nextInt();
	scanner.nextLine();
	System.out.println("Enter the course name:");
	String course=scanner.nextLine();
	String query="INSERT INTO students(name,age,course) VALUES(?,?,?)";
	try
	{
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setString(1, name);
		ps.setInt(2, age);
		ps.setString(3, course);
		ps.executeUpdate();
		System.out.println("Student name added sucessfully...");
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	
}
public void view_student()
{
	System.out.println("Enter the student id:");
	int id=scanner.nextInt();
	String query="SELECT*FROM students WHERE id=?";
	try
	{
		PreparedStatement ps=connection.prepareStatement(query);
		ps.setInt(1, id);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			System.out.println("Id:"+rs.getInt("id"));
			System.out.println("Name:"+rs.getString("name"));
			System.out.println("Age:"+rs.getInt("age"));
			System.out.println("Course:"+rs.getString("course"));
			
		}
		else
		{
			System.out.println("Student name not found!..");
		}
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
}
public void update_student()
{
	System.out.println("Enter the student id:");
	int id=scanner.nextInt();
	scanner.nextLine();
	System.out.println("what do you need to update?");
	System.out.println("1,name");
	System.out.println("2,age");
	System.out.println("3,course");
	System.out.println("4,exit");
	int choice=scanner.nextInt();
	scanner.nextLine();
	String query="";
	try
	{
		PreparedStatement ps;
		switch(choice)
		{
		case 1:
			System.out.println("Enter the new name:");
			String name=scanner.nextLine();
			query="UPDATE students SET name=? WHERE id=?";
			ps=connection.prepareStatement(query);
			ps.setString(1, name);
			ps.setInt(2, id);
			break;
		case 2:
			System.out.println("Enter the new age:");
			int age=scanner.nextInt();
			scanner.nextLine();
			query="UPDATE students SET age=? WHERE id=?";
			ps=connection.prepareStatement(query);
			ps.setInt(1, age);
			ps.setInt(2, id);
			break;
		case 3:
			System.out.println("Enter the new course name:");
			String course=scanner.nextLine();
			query="UPDATE students SET course=? WHERE id=?";
			ps=connection.prepareStatement(query);
			ps.setString(1, course);
			ps.setInt(2, id);
			break;
		case 4:
			System.out.println("Thank you...");
			System.exit(0);
			return;
			default:
				System.out.println("Invalid choice..");
				return;
		}
		int rows=ps.executeUpdate();
		if(rows>0)
		{
			System.out.println("Updated successfully...");
		}
		else
		{
			System.out.println("Student not found.");
		}
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
}
public void delete_student()
{
	System.out.println("Enter the student id for deleting:");
	int id=scanner.nextInt();
	String query="DELETE FROM students WHERE id=? ";
	try
	{
	PreparedStatement ps=connection.prepareStatement(query);
	ps.setInt(1, id);
	int rows=ps.executeUpdate();
    if(rows>0)
    {
	System.out.println("Deleted successfully");
    }
    else
    {
    	System.out.println("student id not found..");
    }
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
try

{
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ts36","root","password");
	Scanner scanner=new Scanner(System.in);
	student s=new student(con,scanner);
	System.out.println("Enter the email:");
	String email=scanner.nextLine();
	System.out.println("Enter the pin:");
	String pin=scanner.nextLine();
	if(s.emailexists(email))
	{
		if(s.login(email,pin))
		{
			int choice;
			while(true)
			{
				System.out.println("1.Add student");
				System.out.println("2.view student");
				System.out.println("3.update student");
				System.out.println("4.delete student");
				System.out.println("5.exit...");
				choice=scanner.nextInt();
				scanner.nextLine();
				switch(choice)
				{
				case 1:
					s.add_student();
					continue;
				case 2:
					s.view_student();
					continue;
				case 3:
					s.update_student();
					continue;
				case 4:
					s.delete_student();
					break;
				case 5:
					System.out.println("Thank you..");
					System.exit(0);
					default:
						System.out.println("Invalid choice");
				}
			}
		}
		else
		{
			System.out.println("Wrong pin..");
		}
	}
	else
	{
		System.out.println("email doesn't exist...");
		System.out.println("Try again.");
	}
}
catch(Exception e)
{
	e.printStackTrace();
}
	}

}
