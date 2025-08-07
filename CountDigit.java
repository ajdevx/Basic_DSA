import java.util.*;
import java.io.*;
public class Main {
  public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        //count digit in a Number
        
        int count =0;
        while( n!=0 ){
          n = n/10;
          count++;
        }
        System.out.println(count);
      }
  
}
