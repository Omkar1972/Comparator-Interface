import java.util.*;  

class AgeComparator implements Comparator{  
	
public int compare(Object o1,Object o2){  
	
  student s1=(student)o1;  
   student s2=(student)o2;  
  
   if(s1.age==s2.age)  
      return 0;  
   
    else if(s1.age>s2.age)  
    	
      return 1;  
      else  
        return -1;  
    }  
}  