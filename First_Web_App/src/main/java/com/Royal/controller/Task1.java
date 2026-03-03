package com.Royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//STUDENT REGISTRATION MODULE

public class Task1 extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		
		Enumeration<String> e = request.getParameterNames();
		
		while(e.hasMoreElements()) {
			String paraName = e.nextElement();
			
			String paraValue = request.getParameter(paraName);
			
			if (paraValue==" "){
				out.print("Invalid");
			}
	}
	
//	@Override
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//	{
//		PrintWriter out = 	response.getWriter();
//		out.print("<b>LoginServlet ---Hi I am Get Request--Handled By doGet()</b><br>");
//		
//		Enumeration<String> e = request.getParameterNames();// userName,password
//		
//		while(e.hasMoreElements()) 
//		{
//			String paramName = e.nextElement();
//			
//			String paramValue = request.getParameter(paramName);
//			
//			out.print("<b>"+paramName+" </b>" + paramValue+"<br>");
//		}
		
//		String userName = request.getParameter("userName");
//		String password = request.getParameter("password");
		
//		out.print("<b>password </b>" + password+"<br>");
		
	}
}

//package com.Royal.controller;
//
//import java.io.IOException;
//
//import jakarta.servlet.RequestDispatcher;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;

//public class Registration extends HttpServlet {
//
//	  protected void doPost(HttpServletRequest req, HttpServletResponse resp)
//	            throws ServletException, IOException {
//
//	        String name = req.getParameter("name");
//	        String enroll = req.getParameter("enroll");
//	        String branch = req.getParameter("branch");
//	        String sem = req.getParameter("sem");
//
//	        // Validation - no field should be empty
//	        if (name.isEmpty() || enroll.isEmpty() || branch.isEmpty() || sem.isEmpty()) {
//
//	            req.setAttribute("error", "All fields are required!");
//	            RequestDispatcher rd = req.getRequestDispatcher("studentForm.jsp");
//	            rd.include(req, resp);
//
//	        } else {
//
//	            // Forward to success page with message
//	            req.setAttribute("name", name);
//	            req.setAttribute("enroll", enroll);
//	            req.setAttribute("branch", branch);
//	            req.setAttribute("sem", sem);
//
//	            RequestDispatcher rd = req.getRequestDispatcher("success.jsp");
//	            rd.forward(req, resp);
//	        }
//	    }
//}