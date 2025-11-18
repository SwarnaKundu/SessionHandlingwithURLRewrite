package servletpack;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;

public class SubPage01 extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        try 
        {
            String tok=request.getRequestedSessionId(); //fetching unique token from url
            String routeMap="";
            String uid= request.getParameter("h1");
            String mail= request.getParameter("h2");
            String pwd= request.getParameter("h3");            
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>URL Rewriting SubPage01</title>");
            out.println("</head>");
            out.println("<body>");
            if(uid!=null)
            {
                out.println("<h2>User ID :"+uid+"</h2>");
                out.println("<h2>Email ID:"+mail+"</h2>");
                out.println("<h2>Password:"+pwd+"</h2>");
                routeMap= "From Login Page";
            }
            else
            {
                routeMap= "From SubPage02";
            }
            out.println("<h2>Navigation Route:"+routeMap+"</h2>");
            out.println("<h2>Session ID:"+tok+"</h2>");
            String path= response.encodeURL("SubPage02;jsessionid="+tok);
            out.println("Goto <a href="+path+">SubPage02</a>");
            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
