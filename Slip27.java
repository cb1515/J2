import javax.swing.*;
class slip27a 
{
 public static void main(String[] args) 
 {
        // data
  String data[][] = {
            {"1","ABC College","Nashik","2000"},
            {"2","XYZ College","Pune","1995"}
        };

        // column names
        String col[] = {"CID","CName","Address","Year"};

        // create table
        JTable t = new JTable(data, col);

        // frame
        JFrame f = new JFrame();
        f.add(new JScrollPane(t));

        f.setSize(400,200);
        f.setVisible(true);
    }
}

//b
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class SessionDemo extends HttpServlet 
{
 public void doGet(HttpServletRequest req, HttpServletResponse res)
 throws IOException {

 PrintWriter out = res.getWriter();

 // create/get session
 HttpSession session = req.getSession();

  // set inactive time (in seconds)
 session.setMaxInactiveInterval(30);  // 30 seconds

 out.println("Session timeout set to 30 seconds");
}
}