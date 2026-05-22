package com.jspiders.latestfullproject;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet(urlPatterns ="/signup")
public class SignUp extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String sid = req.getParameter("id");
	int id=Integer.parseInt(sid);
	
	String name = req.getParameter("nm");
	String password = req.getParameter("pw");
	
	String smarks = req.getParameter("mk");
	double marks = Double.parseDouble(smarks);
	
	String address = req.getParameter("ad");
	
	String ddl="create table Student(id integer(4),name varchar(20),password varchar(20),marks double(4,2),address varchar(20),primary key(id))";
	String dml="insert into servletlatestpro26.Student values(?,?,?,?,?)";
	
	Connection con=null;
	Statement st=null;
	PreparedStatement pst=null;
	ResultSet rst=null;
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/servletlatestpro26?createDatabaseIfNotExist=true","root","admin");
		st=con.createStatement();
		//st.execute(ddl);
	pst= con.prepareStatement(dml);
	
	pst.setInt(1, id);
	pst.setString(2, name);
	pst.setString(3, password);
	pst.setDouble(4, marks);
	pst.setString(5, address);
	pst.executeUpdate();
	
	PrintWriter out = resp.getWriter();
	out.println("<html><body><h1>Account is succefully created</h1></body></html>");
	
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
