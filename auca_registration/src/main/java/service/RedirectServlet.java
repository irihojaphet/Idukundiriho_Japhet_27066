package service;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RedirectServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get the search query parameter
        String searchQuery = request.getParameter("searchQuery");
        
        // Build Google search URL with the query parameter
        String googleUrl = "https://www.google.com/search?q=";
        
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            // URL encode the search query
            String encodedQuery = java.net.URLEncoder.encode(searchQuery, "UTF-8");
            googleUrl += encodedQuery;
        }
        
        // Use sendRedirect to redirect to Google
        response.sendRedirect(googleUrl);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Also handle POST requests
        doGet(request, response);
    }
}
