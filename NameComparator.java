import java.util.*;  

class NameComparator implements Comparator{  
	
public int compare(Object o1,Object o2){  
	
	student s1=(student)o1;  
	student s2=(student)o2;  
	  
	return s1.name.compareTo(s2.name);  
    }  
}  