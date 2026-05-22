package com.jspiders.latestfullproject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet(urlPatterns = "/login")
public class FirstLogin extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("nm");
	String password = req.getParameter("pw");
	
	Connection con=null;
	Statement st=null;
	PreparedStatement pst=null;
	ResultSet rst=null;
	String dql="select * from servletlatestpro26.Student where(name=? AND password=?) ";  
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/servletlatestpro26?createDatabaseIfNotExist=true","root","admin");
		
	pst= con.prepareStatement(dql);
	
	
	pst.setString(1, name);
	pst.setString(2, password);
	 rst = pst.executeQuery();
	 
	if(rst.next())
	 {
		 int oId = rst.getInt("id");
		 String oName = rst.getString("name");
		 String oPassword = rst.getString("password");
		 double oMarks = rst.getDouble("marks");
		 String oAddress = rst.getString("address");
		 
		 HttpSession session = req.getSession();
		 session.setAttribute("word", " Hello "+ oName +" welcome to your profile you get "+ oMarks +" and you are from "+ oAddress );
		 RequestDispatcher requestDispatcher = req.getRequestDispatcher("/welcome.jsp");
		 requestDispatcher.forward(req, resp);
	 }
	else
	{
		PrintWriter out = resp.getWriter();
		out.println("<h1>Invalid  Name & Password please reenter</h1>");

		RequestDispatcher requestDispatcher = req.getRequestDispatcher("index.html");
		requestDispatcher.include(req, resp);
	}
	
	} catch (ClassNotFoundException | SQLException e) {
	
		e.printStackTrace();
	}
	finally {
		if(con!=null)
		{
			try {
				con.close();
			}catch(SQLException s)
			{
			s.printStackTrace();
			}
		}
	}
}
}
