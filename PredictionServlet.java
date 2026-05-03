import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PredictionServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)
throws ServletException, IOException {

int studentId = Integer.parseInt(request.getParameter("student_id"));

int attendance = Integer.parseInt(request.getParameter("attendance"));
int studyhours = Integer.parseInt(request.getParameter("studyhours"));
int assignments = Integer.parseInt(request.getParameter("assignments"));
int quizzes = Integer.parseInt(request.getParameter("quizzes"));

double score = (attendance * 0.4) + (studyhours * 5) + (assignments * 3) + (quizzes * 2);

String grade;
String risk;

if(score >= 75){
grade="A";
risk="Low";
}
else if(score >=50){
grade="B";
risk="Medium";
}
else{
grade="C";
risk="High";
}

request.setAttribute("studentId", studentId);
request.setAttribute("score", score);
request.setAttribute("grade", grade);
request.setAttribute("riskLevel", risk);

RequestDispatcher rd = request.getRequestDispatcher("jsp/recommendation.jsp");
rd.forward(request,response);

}
}