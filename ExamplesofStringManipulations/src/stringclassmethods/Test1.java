package stringclassmethods;

public class Test1 {

	public static void main(String[] args) {
		System.out.println("STRING METHODS  :");
		System.out.println("-----------------------");
		//length()
		String str1="prabhas";
		System.out.println(str1);
		System.out.println(str1.length());
		//toString()
		String str=str1.toString();
		System.out.println(str);
		
		System.out.println();
		
		//equals()
		String str2=new String("rebal");
		String str3= new String("prabhas");
		String str4= new String("rebal");
		
		System.out.println(str2==str4); //false
		System.out.println(str2.equals(str3));
		System.out.println(str3.equals(str4));
		System.out.println(str4.equals(str2));//true
		
		System.out.println();
		
		//equalsIgnoreCase
		String str5=new String("rebal star prabhas");
		String str6=new String("REBAL STAR PRABHAS");
		System.out.println(str5.equalsIgnoreCase(str6));
		
		System.out.println();
		//startswith(),endswith(),contains();
		System.out.println(str5.startsWith("rebal"));
		System.out.println(str5.endsWith("prabhas"));
		System.out.println(str5.contains("star"));
		System.out.println(str5.contains("rebalsaab"));
		
		System.out.println();
		
		//compareTo
		String str7="salaar";
		String str8= "prabhas";
		int res=str7.compareTo(str8);
		System.out.println(res);
		
		
		System.out.println(str7.compareTo(str8));//true
		
		System.out.println();
		
		//charAt()
		System.out.println(str7.charAt(2));
		System.out.println(str7.charAt(5));
		System.out.println();
		
		
		//index0f(),lastIndexof(),replace()
		System.out.println(str7.indexOf("a"));
		System.out.println(str7.indexOf("a",2));
		System.out.println(str7.lastIndexOf("a"));
		System.out.println(str7.replace("l","L" ));
		
		System.out.println();
		
	//getBytes()
		
		String str9=new String("rebal star prabhas");
		System.out.println(str9);
	    byte[]	bytes=str9.getBytes();
	    for(byte b :bytes) {
	    	System.out.println(b+"  -----> "+(char)b);
	    	
	    	
	    	//subString(int startIndex,int endIndex)
	    	System.out.println(str9.substring(6));
	    	System.out.println(str9.substring(6,10));
	    	
	    	//concat()
	    	
	    	String str10=new String("rebal star prabhas");
	    	String str11=str10.concat(" raju");
	    	System.out.println(str10);
	    	System.out.println(str11);
	    	
	    	System.out.println();
	    	
	    	//tocharArray()
	    	
	    	char [] c=str10.toCharArray();
	    	for(char ca :c) {
	    		System.out.print(ca+"  ");
	    	}
	    }
	    System.out.println();
	    //split()
	    
	    String str12=new String("rebal star prabhas");
	    System.out.println(str12);
	    
	    String [] strr=str12.split(" ");
	    for(String st :strr) {
	    	System.out.println(st);
	    }
	    
	    System.out.println();
	    //toLowercase(),touppercase()
	    
	    System.out.println(str12.toLowerCase());
	    System.out.println(str12.toUpperCase());
	    
	    //trim()
	    String str13= new String("   salaar    ");
	    System.out.println(str13);
	    String str14=str13.trim();
	    System.out.println(str14);
	    
	    System.out.println(str13==str14);
	    
	}

}
