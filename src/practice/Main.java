package practice;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student();

        student1.studentName = "Nguyễn Văn A";
        student1.studentId = "SV001";
        student1.age = 20;

        student2.studentName = "Trần Thị B";
        student2.studentId = "SV002";
        student2.age = 23;

        System.out.println("********** Thông tin sinh viên 1 *********");
        student1.displayData();
        double avg1 = student1.calculateAvgScore(8.0, 7.5, 9.0);
        System.out.println("Điểm trung bình: " + avg1);

        System.out.println("\n********** Thông tin sinh viên 2 *********");
        student2.displayData();
        double avg2 = student1.calculateAvgScore(6.5, 8.0, 7.0);
        System.out.println("Điểm trung bình: " + avg2);
    }
}