public class Subject {
    String subjectName;
    int totalClasses;
    int attendedClasses;

    public Subject(String subjectName) {
        this.subjectName = subjectName;
        this.totalClasses = 0;
        this.attendedClasses = 0;
    }

    public void markPresent() {
        totalClasses++;
        attendedClasses++;
        System.out.println("Marked Present for " + subjectName);
    }

    public void markAbsent() {
        totalClasses++;
        System.out.println("Marked Absent for " + subjectName);
    }

    public void checkAttendance() {
        if(totalClasses == 0) {
            System.out.println("No classes yet for " + subjectName);
            return;
        }
        double percentage = (attendedClasses * 100.0) / totalClasses;
        System.out.println("\n--- " + subjectName + " ---");
        System.out.println("Total Classes: " + totalClasses);
        System.out.println("Attended: " + attendedClasses);
        System.out.println("Attendance: " + percentage + "%");

        if(percentage < 75) {
            System.out.println("WARNING! Attendance below 75%!");
        } else {
            System.out.println("Good Attendance!");
        }
    }
}