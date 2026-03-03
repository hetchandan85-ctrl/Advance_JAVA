package com.Royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Login2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");

        
        String correctUser = "het";
        String correctPass = "123";

        out.println("UserName--" + user + "<br>");
        out.println("Password--" + pass + "<br><br>");

        
        if (user.equals(correctUser) && pass.equals(correctPass)) {

            out.println("Login Successfully...<br><br>");
            out.println("Welcome " + user + "<br>");
            out.println("------------------------------<br>");

        } else {

            out.println("Invalid Credentials....!<br>");
            out.println("Plz try again..");

        }
    }
}