package com.sms;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ViewStudentServlet")
public class ViewStudentServlet extends GenericServlet {

    @Override
    public void service(ServletRequest request, ServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Student Details</title>");
        out.println("<style>");
        out.println("body {");
        out.println("  font-family: Arial, sans-serif;");
        out.println("  background: linear-gradient(135deg, #667eea, #764ba2);");
        out.println("  display: flex;");
        out.println("  justify-content: center;");
        out.println("  align-items: center;");
        out.println("  height: 100vh;");
        out.println("}");
        out.println(".container {");
        out.println("  background: white;");
        out.println("  padding: 30px;");
        out.println("  width: 400px;");
        out.println("  border-radius: 10px;");
        out.println("  box-shadow: 0 10px 25px rgba(0,0,0,0.2);");
        out.println("  text-align: center;");
        out.println("}");
        out.println("h2 { margin-bottom: 20px; }");
        out.println(".details p {");
        out.println("  text-align: left;");
        out.println("  margin: 8px 0;");
        out.println("}");
        out.println(".error { color: red; }");
        out.println(".back-btn {");
        out.println("  display: inline-block;");
        out.println("  margin-top: 15px;");
        out.println("  padding: 8px 15px;");
        out.println("  background: #667eea;");
        out.println("  color: white;");
        out.println("  text-decoration: none;");
        out.println("  border-radius: 5px;");
        out.println("}");
        out.println(".back-btn:hover { background: #5a67d8; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student WHERE id=?");

            ps.setInt(1, Integer.parseInt(request.getParameter("id")));
            ResultSet rs = ps.executeQuery();

            out.println("<h2>Student Details</h2>");

            if (rs.next()) {
                out.println("<div class='details'>");
                out.println("<p><strong>ID:</strong> " + rs.getInt("id") + "</p>");
                out.println("<p><strong>Name:</strong> " + rs.getString("fullname") + "</p>");
                out.println("<p><strong>Age:</strong> " + rs.getInt("age") + "</p>");
                out.println("<p><strong>Email:</strong> " + rs.getString("email") + "</p>");
                out.println("</div>");
            } else {
                out.println("<h3 class='error'>Student Not Found!</h3>");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println("<h3 class='error'>Error: " + e.getMessage() + "</h3>");
        }

        out.println("<a href='view.html' class='back-btn'>Back</a>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}

