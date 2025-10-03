public class TestMyArrayList {
  
	public static void main(String[] args) {
   
	MyArrayList<Integer> list = new MyArrayList<Integer>();
	
    
	
	list.add(0,new Integer(3));
    
	list.add(1,new Integer(8));
    
	list.add(2,new Integer(17));
    
	list.add(3,new Integer(20));
        
        list.add(4,new Integer(2));
	
   	System.out.println("Original List : "+list.sortList());

	list.insertSorted(new Integer(199));

	System.out.println();
	
        System.out.println("Sorted  list after an element is add:" +list);
        
	}
}