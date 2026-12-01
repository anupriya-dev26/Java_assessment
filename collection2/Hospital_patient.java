package collection2;


import java.util.ArrayList;
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.Stack;
import java.util.TreeSet;
import java.util.TreeMap;

public class Hospital_patient {

    public static void main(String[] args) {

    	//ArrayList 
        ArrayList<String> patient = new ArrayList<>();
        patient.add("kumaran");
        patient.add("anupriya");
        patient.add("kutty");
        patient.add("anu");

        System.out.println("Patient List:"+patient);


      //Deque
        Deque<String> waiting = new ArrayDeque<>();
        waiting.addFirst("vishal");
        waiting.addLast("nirmala");
        waiting.addFirst("pragu");

        System.out.println("Waiting Patients:"+ waiting);


      //HashMap 
        HashMap<Integer, String> patientrecord = new HashMap<>();
        patientrecord.put(1001, "ramya");
        patientrecord.put(1002, "pacha");
        patientrecord.put(1003, "vishnu");

        System.out.println("Patient Records:"+ patientrecord);


      //PriorityQueue 
        PriorityQueue<Integer> emergency = new PriorityQueue<>();
        emergency.add(3);
        emergency.add(1);
        emergency.add(2);
        
        System.out.println("Emergency Priority:");

        while (!emergency.isEmpty()) {
            System.out.println(emergency.poll());

        }


      //HashSet 
        HashSet<String> contact = new HashSet<>();
        contact.add("9786741645");
        contact.add("9789364839");
        contact.add("8263792082");
        contact.add("6273893393");

        System.out.println("Contact Numbers:"+contact);

        
        //Stack 
        Stack<String> visited = new Stack<>();
        visited.push("kumaran");
        visited.push("kumaran");
        visited.push("kutty");

        System.out.println("Recently Visited:"+visited);
        System.out.println("Last Visited:"+visited.pop());


        
        //TreeSet 
        TreeSet<Integer> patientid = new TreeSet<>();
        patientid.add(1001);
        patientid.add(1002);
        patientid.add(1003);

        System.out.println("Sorted Patient IDs:"+patientid);


      //TreeMap 
        TreeMap<Integer, String> patientdetails = new TreeMap<>();
        patientdetails.put(1003, "vishal");
        patientdetails.put(1001, "vishnu");
        patientdetails.put(1002, "anbu");

        System.out.println("Sorted Patient Details:"+patientdetails);

    }
}