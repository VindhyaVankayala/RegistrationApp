

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String uname = request.getParameter("uname");
		String emailId = request.getParameter("uemail");
		String upassword = request.getParameter("password");
		String ucity = request.getParameter("ucity");
		
		Model m1 = new Model();
		m1.setUname(uname);
		m1.setEmailId(emailId);
		m1.setUpassword(upassword);
		m1.setUcity(ucity);
		
		int rows = m1.register();
		
		HttpSession session = request.getSession();
		session.setAttribute("name", uname);
		
		if(rows==0)
		{
			response.sendRedirect("/RegistrationApp/failure.jsp");
			
		}
		else
		{
			response.sendRedirect("/RegistrationApp/success.jsp");
		}
		
	}

}
