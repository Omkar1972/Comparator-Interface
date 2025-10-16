import java.util.*;  
import java.io.*;  
  
class Test{  
   public static void main(String args[]){  
  
      ArrayList al=new ArrayList();  
      al.add(new student(101,"Vijay",23));  
      al.add(new student(106,"Ajay",27));  
      al.add(new student(105,"Jai",21));  
  
      System.out.println("Sorting by Name");  
  
     Collections.sort(al,new NameComparator());  
        Iterator itr=al.iterator();  
         while(itr.hasNext()){  
        	 
      student st=(student)itr.next();  
        System.out.println(st.rollno+" "+st.name+" "+st.age);  
        
      }  
  
      System.out.println();


     System.out.println("Sorting by age");  
  
       Collections.sort(al,new AgeComparator()); 
       
        Iterator itr2=al.iterator();  
       while(itr2.hasNext()){  
      student st=(student)itr2.next();  
     System.out.println(st.rollno+" "+st.name+" "+st.age);  
    }  
  
   }  
 }  