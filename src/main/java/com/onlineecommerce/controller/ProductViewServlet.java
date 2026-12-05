package com.onlineecommerce.controller;

import java.io.IOException;
import java.util.List;

import com.onlineecommerce.dao.ProductDAO;
import com.onlineecommerce.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/products")
public class ProductViewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String keyword = request.getParameter("keyword");
        String maxPrice = request.getParameter("maxPrice");

        ProductDAO dao = new ProductDAO();

        List<Product> products;


        if(keyword != null && maxPrice != null 
                && !keyword.isEmpty()
                && !maxPrice.isEmpty()) {

            products = dao.searchProducts(
                    keyword,
                    Double.parseDouble(maxPrice)
            );

        } else {

            products = dao.getAllProducts();

        }


        request.setAttribute("products", products);

        request.getRequestDispatcher("products.jsp")
               .forward(request, response);
    }
}