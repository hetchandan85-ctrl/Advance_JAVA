package com.Royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.Royal.bean.UserBean;
import com.Royal.dao.UserDao;
import com.Royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.PrintWriter;
import java.util.Enumeration;

public class LoginServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		PrintWriter out=	response.getWriter();
		RequestDispatcher rd = null;
		
		if(StringUtils.isValidString(username) && StringUtils.isValidString(password)) 
		{
			UserDao userDao = new UserDao();
			
			UserBean userBean = userDao.authenticateLogin(username, password);
			
			if(userBean != null) 
			{
				// session create 
				HttpSession session = request.getSession();
				
				session.setAttribute("userBean", userBean);
				
				rd = request.getRequestDispatcher("studentregi.jsp");
			}else 
			{
				request.setAttribute("loginError", "<font color='red'> Please Enter Valid Username and Password.</font");
				rd = request.getRequestDispatcher("login.jsp");
			}
		}else 
		{
			request.setAttribute("loginError", "<font color='red'> Please Enter Valid Username and Password.</font");
			rd = request.getRequestDispatcher("login.jsp");
		}
		
		rd.forward(request, response);
	}
	// htmlform(get)------servlet---doGet()---Works
//		@Override
//		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//		{
//			PrintWriter out = 	response.getWriter();
//			out.print("<b>LoginServlet ---Hi I am Get Request--Handled By doGet()</b><br>");
//			
//			Enumeration<String> e = request.getParameterNames();// userName,password
//			
//			while(e.hasMoreElements()) 
//			{
//				String paramName = e.nextElement();
//				
//				String paramValue = request.getParameter(paramName);
//				
//				out.print("<b>"+paramName+" </b>" + paramValue+"<br>");
//			}
//			
////			String userName = request.getParameter("userName");
////			String password = request.getParameter("password");
//			
////			out.print("<b>password </b>" + password+"<br>");
//			
//		}
//		
//		// htmlform(post)-----servlet---doGet()---Works
//		@Override
//		protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//		{
//			doGet(request, response);
//		}
		
//		@Override
//		protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//		{
//			PrintWriter out = 	response.getWriter();
//			out.print("<b>LoginServlet </b><br>");
//			
//			Enumeration<String> e = request.getParameterNames();// userName,password
//			
//			while(e.hasMoreElements()) 
//			{
//				String paramName = e.nextElement();
//				
//				String paramValue = request.getParameter(paramName);
//				
//				out.print("<b>"+paramName+" </b>" + paramValue+"<br>");
//			}
//			
//			String userName = request.getParameter("userName");
//			String password = request.getParameter("password");
//			
//			out.print("<b>password </b>" + password+"<br>");
//		}
}