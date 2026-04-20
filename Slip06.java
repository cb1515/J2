import java.util.*;
public class slip6a 
{
 public static void main(String[] args) 
 {
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter number of elements: ");
  int n = sc.nextInt();
  TreeSet<Integer> set = new TreeSet<>();
  System.out.println("Enter elements:");
  for (int i = 0; i < n; i++) 
  {
   int num = sc.nextInt();
   set.add(num); // duplicates automatically ignored
  }
  System.out.println("Sorted elements (no duplicates):");
  System.out.println(set);
  System.out.print("Enter element to search: ");
  int search = sc.nextInt();
  if (set.contains(search)) 
  {
    System.out.println("Element found");
  } 
  else 
  {
   System.out.println("Element not found");
  }
  sc.close();
 }
}

//b
class TrafficSignal extends Thread
{
 public void run() 
 {
  try 
  {
    while (true) 
    {
     System.out.println("🔴 RED - Stop");
     Thread.sleep(3000);

     System.out.println("🟢 GREEN - Go");
     Thread.sleep(3000); 

     System.out.println("🟡 YELLOW - Ready");
     Thread.sleep(2000); 
    }
   } 
   catch (InterruptedException e) 
   {
    System.out.println("Signal Interrupted");
   }
  }
}
public class slip6b 
{
 public static void main(String[] args) 
 {
  TrafficSignal t = new TrafficSignal();
  t.start(); // start thread
 }
}