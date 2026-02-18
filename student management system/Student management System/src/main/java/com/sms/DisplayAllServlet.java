package com.sms;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/display")
public class DisplayAllServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            out.println("<html><head>");
            out.println("<title>All Students</title>");
            out.println("<style>");

            out.println("body { font-family: Arial; background: linear-gradient(to right,#4b2c82,#d4145a); }");
            out.println(".container { background:white; width:90%; margin:40px auto; padding:20px; border-radius:10px; }");
            out.println("table { width:100%; border-collapse:collapse; }");
            out.println("th, td { border:1px solid #ddd; padding:8px; text-align:center; }");
            out.println("th { background:#4b2c82; color:white; }");
            out.println("tr:nth-child(even){ background:#f2f2f2; }");

            out.println("</style>");
            out.println("</head><body>");

            out.println("<div class='container'>");
            out.println("<h2>All Students</h2>");

            out.println("<table>");
            out.println("<tr>");
            out.println("<th>ID</th>");
            out.println("<th>Full Name</th>");
            out.println("<th>Father Name</th>");
            out.println("<th>Mother Name</th>");
            out.println("<th>Age</th>");
            out.println("<th>Gender</th>");
            out.println("<th>Email</th>");
            out.println("<th>Phone</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("fullname") + "</td>");
                out.println("<td>" + rs.getString("fathername") + "</td>");
                out.println("<td>" + rs.getString("mothername") + "</td>");
                out.println("<td>" + rs.getInt("age") + "</td>");
                out.println("<td>" + rs.getString("gender") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + rs.getString("phone") + "</td>");
                
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</div>");
            out.println("</body></html>");

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}

