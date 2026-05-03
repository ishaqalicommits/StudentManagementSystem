import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/AddStudentServlet")

public class AddStudentServlet extends HttpServlet {

 protected void doPost(HttpServletRequest request,
 HttpServletResponse response)
 throws ServletException, IOException {

  String name = request.getParameter("name");
  String gender = request.getParameter("gender");
  String dob = request.getParameter("dob");
  String email = request.getParameter("email");
  String phone = request.getParameter("phone");
  String department = request.getParameter("department");
  int year = Integer.parseInt(request.getParameter("year"));

  try{

   Connection con = DBConnection.getConnection();

   PreparedStatement ps = con.prepareStatement(
   "INSERT INTO students(name,gender,dob,email,phone,department,year_of_study) VALUES(?,?,?,?,?,?,?)");

   ps.setString(1,name);
   ps.setString(2,gender);
   ps.setString(3,dob);
   ps.setString(4,email);
   ps.setString(5,phone);
   ps.setString(6,department);
   ps.setInt(7,year);

   ps.executeUpdate();

   response.sendRedirect("jsp/student_dashboard.jsp");

  }catch(Exception e){
   e.printStackTrace();
  }

 }
}