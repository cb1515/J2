//1
<html>
<body>
<form method="post">
    Enter Number:
    <input type="text" name="num">
    <input type="submit">
</form>
<%
String n = request.getParameter("num");
if(n != null) {
    String words = "";
    for(int i = 0; i < n.length(); i++) {
        char c = n.charAt(i);

        if(c=='0') words += "Zero ";
        if(c=='1') words += "One ";
        if(c=='2') words += "Two ";
        if(c=='3') words += "Three ";
        if(c=='4') words += "Four ";
        if(c=='5') words += "Five ";
        if(c=='6') words += "Six ";
        if(c=='7') words += "Seven ";
        if(c=='8') words += "Eight ";
        if(c=='9') words += "Nine ";
    }
    out.println("<font color='red'>" + words + "</font>");
}
%>
</body>
</html>
//2
import javax.swing.*;
class BlinkImage extends Thread 
{
 JLabel label;
 BlinkImage(JLabel l) 
 {
  label = l;
 }
 public void run() 
 {
  try
  {
   while(true) 
   {
    label.setVisible(false);  // hide image
    Thread.sleep(500);

    label.setVisible(true);   // show image
    Thread.sleep(500);
   }
  } catch(Exception e) {}
 }
}
public class slip20b 
{
 public static void main(String[] args) 
 {
  JFrame f = new JFrame();
  // load image (give correct path)
  ImageIcon img = new ImageIcon("image.jpg");
  JLabel l = new JLabel(img);
  f.add(l);
  f.setSize(300,300);
  f.setVisible(true);

  // start blinking
  new BlinkImage(l).start();
 }
}