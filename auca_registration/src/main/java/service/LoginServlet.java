package service;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Set content type
        response.setContentType("text/html;charset=UTF-8");
        
        // Get username and password parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Get PrintWriter to write response
        PrintWriter out = response.getWriter();
        
        try {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Login Result</title>");
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0; background-color: #f4f4f4; }");
            out.println(".result-container { background-color: white; padding: 30px; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); text-align: center; }");
            out.println("h2 { color: #333; }");
            out.println(".weak { color: #d32f2f; }");
            out.println(".welcome { color: #4CAF50; }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='result-container'>");
            
            // Check password length
            if (password != null && password.length() < 8) {
                // Password is weak
                out.println("<h2 class='weak'>Hello " + (username != null ? username : "User") + ", your password is weak. Try a strong one.</h2>");
            } else {
                // Password is strong
                out.println("<h2 class='welcome'>Welcome " + (username != null ? username : "User") + "</h2>");
            }
            
            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        } finally {
            out.close();
        }
    }
}
