
import java.util.*;
public class app_test {

	public static void main(String[] args) {
   int a=10;
   int b=20;
    
   int sum=a+b;
   System.out.print("testing java application");
   System.out.print("value of a" +a);
   System.out.print("value of b" +b);
   System.out.print("calculate sum"+sum);
   if(sum==30) {
	   
	   System.out.print("testing passed");
	}else {
		throw new RuntimeException("testing Failed");
	}

}
}
