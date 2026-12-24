package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class helloservlet
 */
@WebServlet("/helloservlet")
public class helloservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public helloservlet() {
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

	        response.getWriter().println("<html>");
	        response.getWriter().println("<head>");
	        response.getWriter().println("<title>Hello World</title>");
	        response.getWriter().println("</head>");

	        response.getWriter().println("<body>");
	        response.getWriter().println("<h1>Hello World!</h1>");
	        response.getWriter().println("<h3>My First Servlet Program</h3>");
	        response.getWriter().println("</body>");

	        response.getWriter().println("</html>");
	}
 
	   

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
