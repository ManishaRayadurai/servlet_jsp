package com.kce.com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.Cookie;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public LoginServlet() {
        // TODO Auto-generated constructor stub
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		if(email.equalsIgnoreCase("administrator@kce.ac.in")) {
			RequestDispatcher rd = request.getRequestDispatcher("AdminServlet");
			rd.forward(request, response);
		}
		else {
//			HttpSession session=request.getSession();
//			//String emailsplit[]=email.split("@");
//			session.setAttribute("email",email.split("@")[0]);
//			session.setAttribute("password",password);
			Cookie c=new Cookie("email",email.split("@")[0]);
			response.addCookie(c);
			RequestDispatcher rd = request.getRequestDispatcher("UserServlet");
			rd.forward(request, response);	
		}
		
	}

}
