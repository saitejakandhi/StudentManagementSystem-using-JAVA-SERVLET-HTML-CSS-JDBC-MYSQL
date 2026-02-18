package com.sms;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String idParam = request.getParameter("id");
        String fullname = request.getParameter("fullname");
        String ageParam = request.getParameter("age");
        String email = request.getParameter("email");

        if (idParam == null || ageParam == null || fullname == null || email == null) {
            out.println("<h3>All fields are required!</h3>");
            return;
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE student SET fullname=?, age=?, email=? WHERE id=?")) {

            ps.setString(1, fullname);
            ps.setInt(2, Integer.parseInt(ageParam));
            ps.setString(3, email);
            ps.setInt(4, Integer.parseInt(idParam));

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h3 style='color:red;'>Student Updated Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red;'>Student Not Found!</h3>");
            }

        } catch (NumberFormatException e) {
            out.println("<h3>Invalid ID or Age format!</h3>");
        } catch (Exception e) {
            out.println("<h3>Something went wrong!</h3>");
            e.printStackTrace();
        }
    }
}
