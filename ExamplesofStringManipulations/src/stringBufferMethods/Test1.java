package stringBufferMethods;

public class Test1 {

	public static void main(String[] args) {
		
		System.out.println("STRINGBUFFER METHODS");
		System.out.println("-------------------------------");
		
		//tostring()
		StringBuffer sb=new StringBuffer("prabhas");
		StringBuffer sb1=new StringBuffer();
		System.out.println(sb);
		String str=sb.toString();
		System.out.println(str);
		
		//capacity()
		System.out.println(sb1.capacity());
		System.out.println(sb +" "+sb.capacity());
		
		//append
		
		StringBuffer sb2=new StringBuffer("rebal");
		StringBuffer sb3=sb2.append(" star");
		StringBuffer sb4=sb3.append(" prabhas");
		
		System.out.println(sb2);
		System.out.println(sb3);
		System.out.println(sb4);
		
		System.out.println();
		//reverse()
		
		StringBuffer sb5=new StringBuffer("rebal star prabhas");
		System.out.println(sb5);
		System.out.println(sb5.reverse());
		
		String str1="bab";
		System.out.println(str1);
		StringBuffer sb6=new StringBuffer(str1);
		StringBuffer sb7=sb6.reverse();
		String str2=sb7.toString();
		
		System.out.println(str2);
		if(str1.equals(str2)) {
			System.out.println(str1+" IS A PALINDROME");
		}else {
			System.out.println(str1+" IS NOT A PALINDROME");
		}
		
		System.out.println();
		//insert()
		
		StringBuffer sb8=new StringBuffer("rebal prabhas");
		System.out.println(sb8);
		System.out.println(sb8.insert(5," star" ));
		
		System.out.println();
		//delete
		System.out.println(sb8.delete(0,5 ));
	}

}
