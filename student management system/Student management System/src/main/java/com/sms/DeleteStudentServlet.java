package com.sms;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM student WHERE id=?");

            ps.setInt(1, Integer.parseInt(request.getParameter("id")));

            int rows = ps.executeUpdate();

            if (rows > 0)
                response.getWriter().println("Student Deleted Successfully!");
            else
                response.getWriter().println("Student Not Found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
