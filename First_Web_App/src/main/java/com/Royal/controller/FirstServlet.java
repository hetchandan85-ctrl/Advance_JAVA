package com.Royal.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FirstServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("FirstServlet--------service()--------Hello World");
		
//		RequestDispatcher rd = request.getRequestDispatcher("xyz1");
//		rd.forward(request, response);
		
		response.sendRedirect("https://www.google.com/");
	}
}