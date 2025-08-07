package motte;
import java.util.*;
public class jumbo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner obj=new Scanner(System.in);
		        char ch=obj.next().charAt(0);
		        if(ch>='a'&& ch<='z'){
		            System.out.println((char)(ch-32));

		        }
		        else if(ch>='A'&&ch<='Z'){
		            System.out.println((char)(ch+32));
		        }
		        else{
		            System.out.println(ch);
		        }
		    }
		}



