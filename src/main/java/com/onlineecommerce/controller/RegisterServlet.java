package com.onlineecommerce.controller;

import java.io.IOException;

import com.onlineecommerce.dao.UserDAO;
import com.onlineecommerce.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String hashedPassword = password;
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(hashedPassword);
        user.setPhone(phone);
        user.setAddress(address);

        UserDAO dao = new UserDAO();

        if (dao.registerUser(user)) {
            response.sendRedirect("user/login.jsp");
        } else {
            response.getWriter().println("<h2>Registration Failed</h2>");
        }
    }
}
