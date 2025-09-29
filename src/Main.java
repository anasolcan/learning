class Person {
    String name;
    int age;
    String adress;
    public Person(String name, int age, String adress) {
        this.name = name;
        this.age = age;
        this.adress = adress;
    }

    public void introduce(){
        System.out.println("Hello, my name is " + name+ " and I am "+ age+ " years old");
        System.out.println("I live in"+ adress);
    }
}


class Student extends Person {
    private String grade;
    private double mark;

    public Student(String name, int age, String adress, String grade, double mark) {
        super(name, age, adress);// echivalent randuri 6-8
        this.grade = grade;
        this.mark = mark;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    //metode
    public void study(){
        System.out.println("I am studying in grade "+ grade);
    }

    public double increasemark(double addition){
        double newMark= mark+addition;
        return newMark;
    }
}


class Teacher extends Person{
    private String subject;
    private String mood;

    public Teacher(String name, int age, String adress, String subject, String mood) {
        super(name, age, adress);
        this.subject = subject;
        this.mood = mood;
    }

    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMood() {
        return mood;
    }
    public void setMood(String mood) {
        this.mood = mood;
    }

    public void teach(){
        System.out.println("I am teaching in subject "+ subject);
    }
}


public class Main{
    public static void main(String[] args){
        Student student1= new Student ("Bob", 14, " Str. Tampei","8th", 5.5);
        Student student2=new Student("john", 17, "Str. Jepilor","10th", 9.5);

        student1.introduce();
        student1.study();

        double newMark= student1.increasemark(1.2);
        System.out.println(newMark);

        Teacher teach1= new Teacher("Mr. Mark", 46, "Str. 2", "English", "mad");
        teach1.teach();


    }
}