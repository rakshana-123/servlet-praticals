package com.student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class studentserlet
 */
@WebServlet("/studentserlet")
public class studentserlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public studentserlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html");
		
//		string name = request.getParameter("sname");
//		string id = request.getParameter("sid");
//		string department = request.getParameter("dept");
//		
//		PrintWriter out = response.getWriter();
//		
//		out.println('<html>');
//		out.println('<body>');
//		out.println('<h2>Student Details<h2>');
//		out.println('<p>Student Name:'+name+'</p>');
//		out.println('<p>Student id:'+id+'</p>');
//		out.println('<p>department:'+department+'</p>');
//		out.println('</body>');
//		out.println('</html>');
//		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		 response.setContentType("text/html;charset=UTF-8");

	        String name = request.getParameter("sname");
	        String id = request.getParameter("sid");
	        String department = request.getParameter("dept");

	        PrintWriter out = response.getWriter();

	        out.println("<h2>Student Details</h2>");
	        out.println("<p>Name: " + name + "</p>");
	        out.println("<p>Student ID: " + id + "</p>");
	        out.println("<p>Department: " + department + "</p>");
	}

}
