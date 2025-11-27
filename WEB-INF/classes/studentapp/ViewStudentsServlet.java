package studentapp;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

public class ViewStudentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Student> students = StudentServlet.getStudents();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>All Students</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");
        out.println("<div class='container'>");
        out.println("<h2>Registered Students 📋</h2>");

        if (students.isEmpty()) {
            out.println("<p>No students registered yet.</p>");
        } else {
            out.println("<table>");
            out.println("<tr><th>Name</th><th>Age</th><th>Course</th></tr>");
            for (Student s : students) {
                out.println("<tr>");
                out.println("<td>" + s.getName() + "</td>");
                out.println("<td>" + s.getAge() + "</td>");
                out.println("<td>" + s.getCourse() + "</td>");
                out.println("</tr>");
            }
            out.println("</table>");
        }

        out.println("<br><a href='index.html'>Back to Registration</a>");
        out.println("</div></body></html>");
    }
}