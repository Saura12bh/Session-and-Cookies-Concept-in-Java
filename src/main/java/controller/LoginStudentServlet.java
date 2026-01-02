package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

@WebServlet("/LoginStudentServlet")
public class LoginStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/cmpevent",
                    "root",
                    "Saurabh2003"
            );

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student WHERE email=? AND password=?"
            );
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("sid");
                String name = rs.getString("sname");
                String em = rs.getString("email");

                HttpSession session = request.getSession(true);
                session.setAttribute("studentId", id);
                session.setAttribute("studentName", name);
                session.setAttribute("email", em);

                response.sendRedirect("UserDashboard.jsp");
            } else {
                response.sendRedirect("Login.html?msg=invalid");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
