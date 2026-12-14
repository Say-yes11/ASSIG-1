public class Course {
    private String courseName;
    private String teacher;
    private Student[] students;

    public Course(String courseName,String teacher,int size){
    this.courseName=courseName;
    this.teacher=teacher;
    students=new Student[size];
    }
    public void addStudent(Student s,int index){
        students[index]=s;
    }
    public double courseAverageGPA(){
        double sum=0;
        for(int i=0;i<students.length;i++){
            sum +=students[i].getGpa();
        }
        return sum / students.length;
    }

    public Student highestCreditStudent(){
        Student best=students[0];
        for(int i=1;i< students.length;i++){
            if(students[i].getCredits() > best.getCredits()) {
                best=students[i];
            }
        }
        return best;
    }
    public String toString(){
        return " Course: " + courseName + " Teacher: " + teacher + " Average GPA: " + courseAverageGPA();
    }
}

