package studentapp;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;

public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static List<Student> students = new ArrayList<>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String course = request.getParameter("course");

        // Create Student object
        Student student = new Student(name, age, course);
        students.add(student);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Registered</title>");
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");
        out.println("<div class='container'>");
        out.println("<h2>Student Registered Successfully ✅</h2>");
        out.println("<a href='index.html'>Add Another Student</a><br>");
        out.println("<a href='view'>View All Students</a>");
        out.println("</div>");
        out.println("</body></html>");
    }

    // Make list available to other servlets
    public static List<Student> getStudents() {
        return students;
    }
}
