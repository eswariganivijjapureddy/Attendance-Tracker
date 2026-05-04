

import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Subject> subjects = new ArrayList<>();
        
        int choice;
        do {
            System.out.println("\n=== Attendance Tracker ===");
            System.out.println("1. Add Subject");
            System.out.println("2. Mark Attendance");
            System.out.println("3. Check Attendance");
            System.out.println("4. Check All Subjects");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.print("Enter Subject Name: ");
                    String name = sc.next();
                    subjects.add(new Subject(name));
                    System.out.println(name + " added successfully!");
                    break;
                    
                case 2:
                    System.out.print("Enter Subject Name: ");
                    String subName = sc.next();
                    boolean found = false;
                    for(Subject s : subjects) {
                        if(s.subjectName.equals(subName)) {
                            found = true;
                            System.out.println("1. Present");
                            System.out.println("2. Absent");
                            System.out.print("Enter choice: ");
                            int att = sc.nextInt();
                            if(att == 1) {
                                s.markPresent();
                            } else {
                                s.markAbsent();
                            }
                        }
                    }
                    if(!found) {
                        System.out.println("Subject not found!");
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter Subject Name: ");
                    String checkName = sc.next();
                    for(Subject s : subjects) {
                        if(s.subjectName.equals(checkName)) {
                            s.checkAttendance();
                        }
                    }
                    break;
                    
                case 4:
                    if(subjects.isEmpty()) {
                        System.out.println("No subjects added yet!");
                    } else {
                        for(Subject s : subjects) {
                            s.checkAttendance();
                        }
                    }
                    break;
                    
                case 5:
                    System.out.println("Goodbye!");
                    break;
                    
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 5);
    }
}