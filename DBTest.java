package com.healthcare.dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DBTest")
public class DBTest extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        Connection connection = DBConnection.getConnection();

        out.println("<html>");
        out.println("<head><title>Database Test</title></head>");
        out.println("<body>");

        if (connection != null) {
            out.println("<h1>Database Connected Successfully! ✅</h1>");
        } else {
            out.println("<h1>Database Connection Failed! ❌</h1>");
        }

        out.println("</body>");
        out.println("</html>");
    }
}