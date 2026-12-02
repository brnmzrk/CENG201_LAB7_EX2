class Student {
    //create the attributes
    int studentId;
    String name;
    int grade;

    public Student(int studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    public String toString() {
        return studentId + " - " + name + " - " + grade;
    }
}