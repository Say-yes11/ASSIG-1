public class Main {
    public static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for(int i=1;i< arr.length;i++){
            if(arr[i].getGpa()>top.getGpa()){
                top=arr[i];
            }
        }
        return top;
    }
    public static int CountHonors(Student[] arr) {
        int count = 0;
        for (int i =0 ; i<arr.length; i++){
            if (arr[i].getGpa() >= 3.5) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr){
        int sum =0;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i].getCredits();
        }
        return sum;
    }

    public static void main(String[] args){
        Student s1 = new Student("Alihan" , "2601" , "SE" );
        Student s2 = new Student("Madina" , "2602" , "CS" );
        Student s3 = new Student("Bekbolat" , "2607" , "IT" );
        Student s4 = new Student("Miras" , "2603" , "BDA" );
        Student s5 = new Student("Aigerim" , "2609" , "IT" );

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.9);
        s2.addCredits(35);

        s3.updateGPA(2.8);
        s3.addCredits(20);

        s4.updateGPA(3.6);
        s4.addCredits(32);

        s5.updateGPA(3.1);
        s5.addCredits(25);


        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        Course course = new Course("OOP Java  ," , "Mr.Krabs   ," , 5);
        course.addStudent(s1,0);
        course.addStudent(s2,1);
        course.addStudent(s3,2);
        course.addStudent(s4,3);
        course.addStudent(s5,4);

        System.out.println(course);
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        Student[] students={s1,s2,s3,s4,s5};

        System.out.println("Top Student: " + getTopStudent(students));
        System.out.println("Honors:  " + CountHonors(students));
        System.out.println("Total Credits: " + totalCredits(students));
    }
}
