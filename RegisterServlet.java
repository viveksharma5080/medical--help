package com.healthcare.dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        // Get form values
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        // Check empty/null values
        if (name == null || email == null || phone == null
                || password == null || confirmPassword == null
                || name.trim().isEmpty()
                || email.trim().isEmpty()
                || phone.trim().isEmpty()
                || password.trim().isEmpty()
                || confirmPassword.trim().isEmpty()) {

            out.println("<h2>Please fill all fields.</h2>");
            out.println("<a href='register.jsp'>Go Back</a>");
            return;
        }

        // Check password
        if (!password.equals(confirmPassword)) {

            out.println("<h2 style='color:red;'>Password and Confirm Password do not match!</h2>");
            out.println("<a href='register.jsp'>Go Back</a>");
            return;
        }

        // Database connection
        Connection connection = null;
        PreparedStatement statement = null;

        try {

            connection = DBConnection.getConnection();

            if (connection == null) {
                out.println("<h2 style='color:red;'>Database connection failed!</h2>");
                return;
            }

            String sql = "INSERT INTO users (name, email, phone, password) VALUES (?, ?, ?, ?)";

            statement = connection.prepareStatement(sql);

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, phone);
            statement.setString(4, password);

            int result = statement.executeUpdate();

            if (result > 0) {

                out.println("<html>");
                out.println("<head>");
                out.println("<title>Registration Successful</title>");
                out.println("</head>");
                out.println("<body style='font-family:Arial;text-align:center;margin-top:100px;'>");

                out.println("<h1 style='color:green;'>Registration Successful! ✅</h1>");
                out.println("<p>Your HealthCare Access account has been created.</p>");

                out.println("<a href='register.jsp'>Register Another User</a><br><br>");
                out.println("<a href='index.html'>Go to Home</a>");

                out.println("</body>");
                out.println("</html>");

            } else {

                out.println("<h2 style='color:red;'>Registration Failed!</h2>");
                out.println("<a href='register.jsp'>Go Back</a>");
            }

        } catch (SQLException e) {

            e.printStackTrace();

            out.println("<h2 style='color:red;'>Database Error!</h2>");
            out.println("<p>" + e.getMessage() + "</p>");
            out.println("<a href='register.jsp'>Go Back</a>");

        } finally {

            try {
                if (statement != null) {
                    statement.close();
                }

                if (connection != null) {
                    connection.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}