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
import java.util.Collections;

public class Student_examination {

    public static void main(String[] args) {

    	//ArrayList 
        ArrayList<String> students = new ArrayList<>();
        students.add("Sowmiya");
        students.add("Surya");
        students.add("Varma");
        students.add("Logu");

        System.out.println("Student List:"+students);


      //Deque 
        Deque<String> registration = new ArrayDeque<>();

        registration.addFirst("Anupriya");
        registration.addLast("Kumaran");
        registration.addFirst("Pragu");

        System.out.println("Registration Waiting:"+registration);


      //HashMap 
        HashMap<Integer, Integer> marks = new HashMap<>();
        marks.put(201, 80);
        marks.put(202, 100);
        marks.put(203, 75);
        marks.put(204, 85);

        System.out.println("Student Marks:"+marks);


      //PriorityQueue
        PriorityQueue<Integer> ranking = new PriorityQueue<>(Collections.reverseOrder());
        ranking.add(85);
        ranking.add(90);
        ranking.add(75);
        ranking.add(95);

        System.out.println("Student Ranking:");

        while (!ranking.isEmpty()) {
            System.out.println(ranking.poll());

        }


      //HashSet 
        HashSet<String> email = new HashSet<>();
        email.add("anupriya@636988@gmail.com");
        email.add("vishal7010@gmail.com");
        email.add("kumaran9786@gmail.com");
        email.add("priya6369@gmail.com");

        System.out.println("Student Emails:"+email);


      //Stack 
        Stack<String> records = new Stack<>();
        records.push("Anupriya");
        records.push("Kumaran");
        records.push("Pragu");

        System.out.println("Student Records:"+records);
        System.out.println("Recently Entered:"+records.pop());


      //TreeSet 
        TreeSet<Integer> rollno = new TreeSet<>();
        rollno.add(103);
        rollno.add(101);
        rollno.add(104);
        rollno.add(102);

        System.out.println("Sorted Roll Numbers:"+rollno);

        
        //TreeMap
        TreeMap<Integer, String> studentdetails = new TreeMap<>();

        studentdetails.put(103, "Anupriya");
        studentdetails.put(101, "Vishal");
        studentdetails.put(104, "Pragu");
        studentdetails.put(102, "Kumaran");

        System.out.println("Sorted Student Details:"+studentdetails);

    }
}