package practice;

public class Student {
    String studentId;
    String studentName;
    int age;

    void displayData() {
        System.out.println("Mã sinh viên: " + this.studentId);
        System.out.println("Tên sinh viên: " + this.studentName);
        System.out.println("Tuổi: " + this.age);
    }

    double calculateAvgScore(double math, double physics, double chemistry) {
        return (math + physics + chemistry) / 3;
    }
}
