package com.Royal.controller;

import java.io.IOException;

import com.Royal.bean.StudentBean;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Servlet4 extends HttpServlet{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		StudentBean s1 = new StudentBean(1,"A",10);
		StudentBean s2 = new StudentBean(2,"B",11);
		StudentBean s3 = new StudentBean(3,"C",12);
				
		ServletContext context = getServletContext();
		
		context.setAttribute("student1", s1);
		context.setAttribute("student2", s2);
		context.setAttribute("student3", s3);

		System.out.println("Servlet4-----Service----s1,s2,s3----Store Into Application");
	}
}