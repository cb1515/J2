class slip15a 
{
 public static void main(String[] args) 
 {
   Thread t = new Thread();
   t.setName("MyThread");   // set name
   t.setPriority(5);        // set priority

   System.out.println("Name: " + t.getName());
   System.out.println("Priority: " + t.getPriority());
 }
}
//b
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class slip15b extends HttpServlet 
{
 public void doGet(HttpServletRequest req, HttpServletResponse res)
 throws IOException 
 {
  PrintWriter out = res.getWriter();
  Cookie c[] = req.getCookies();
  int count = 1;
        // check if cookie exists
  if(c != null) 
  {
   count = Integer.parseInt(c[0].getValue()) + 1;
   out.println("You visited " + count + " times");
  } 
  else 
  {
    out.println("Welcome! First time visit");
  }
        // create cookie
  Cookie ck = new Cookie("visit", String.valueOf(count));
  res.addCookie(ck);
 }
}