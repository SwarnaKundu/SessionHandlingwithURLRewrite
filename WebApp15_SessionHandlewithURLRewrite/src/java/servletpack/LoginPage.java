package servletpack;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.swing.JOptionPane;

public class LoginPage extends HttpServlet {

    private String tok= "";
    private String uid= "";
    private String mail= "";
    private String pwd= "";
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            tok= request.getRequestedSessionId();
            if(tok == null) tok=String.valueOf(new Date().getTime()); //making unique token using millisecond
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LoginPage</title>");
            out.println("</head>");
            out.println("<body onload=frm1.t1.focus()>");
            out.println("<table width=40% align=center>");
            out.println("<tr>");
            out.println("<td align=center>");
            out.println("<form name=frm1 method=post action='#'>");
            out.println("<fieldset>");
            out.println("<legend align=center><h2>Login Form</h2></legend>");
            out.println("<p><h2>User ID  : <input type=text name=t1 size=30 value="+uid+"></h2></p>");
            out.println("<p><h2>Email ID : <input type=text name=t2 size=30 value="+mail+"></h2></p>");
            out.println("<p><h2>Password : <input type=password name=t3 size=30 value="+pwd+"></h2></p>");
            out.println("<input type=Submit value=Login>");
            out.println("<input type=Reset>");
            out.println("</fieldset>");
            out.println("</form>");
            out.println("</td>");
            out.println("</tr>");
            out.println("</table>");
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
            throws ServletException, IOException 
    {
        processRequest(request,response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        try
        {
            uid= request.getParameter("t1");
            mail= request.getParameter("t2");
            pwd= request.getParameter("t3");
            String sql= "SELECT USERID,EMAIL,PASSWORD FROM LOGGER WHERE USERID= '"+uid+"'";
            String driver= "oracle.jdbc.driver.OracleDriver";
            String url= "jdbc:oracle:thin:@localhost:1521:XE";
            String username= "HR";
            String password= "HR";
            Connection con= null;
            Class.forName(driver);
            con= DriverManager.getConnection(url,username,password);
            Statement st= con.createStatement();
            ResultSet rst= st.executeQuery(sql);
            int status=0;
            if(rst.next())
            {
                status=status+1;
                if(rst.getString(2).equals(mail)) status+=2;
                if(rst.getString(3).equals(pwd)) status+=3;
            }
            if(status==6)
            {
                response.setContentType("text/html;charset=UTF-8");
                PrintWriter out = response.getWriter();
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Servlet LoginPage</title>");
                out.println("</head>");
                out.println("<body>");
                String path= response.encodeURL("SubPage01;jsessionid="+tok);
                out.println("<form name= frm2 method=post action="+path+">");
                out.println("<input type=hidden name=h1 value="+uid+">");
                out.println("<input type=hidden name=h2 value="+mail+">");
                out.println("<input type=hidden name=h3 value="+pwd+">");
                out.println("</form>");
                uid=mail=pwd="";                
                out.println("<script type='text/javascript'>document.frm2.submit();</script>"); //programmatic frm2 submit click forward to SubPage01, after verify creds and going to next page
                out.println("</body>");
                out.println("</html>");
            }
            else
            {
                if(status==0)
                {
                    JOptionPane.showMessageDialog(null, "THE KEY VALUE OF USERID IS INVALID");
                    uid=mail=pwd="";                    
                }
                else if(status==1)
                {
                    JOptionPane.showMessageDialog(null, "THE KEY VALUE OF EMAIL AND PASSWORD IS INVALID");
                    mail=pwd="";        
                }
                else if(status==3)
                {
                    JOptionPane.showMessageDialog(null, "THE KEY VALUE OF PASSWORD IS INVALID");
                    pwd="";        
                }
                else if(status==4)
                {
                    JOptionPane.showMessageDialog(null, "THE KEY VALUE OF EMAIL IS INVALID");
                    mail="";        
                }
                processRequest(request,response);

            }            
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}
