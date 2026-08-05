public class OopDemo {
    public static void main(String[] args) {
        Student student = new Student(1, "An", 20);
        student.introduce();

        Person person = new Student(2, "Binh", 21);
        person.introduce();
    }
}

abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public abstract void introduce();
}

class Student extends Person {
    private int id;

    public Student(int id, String name, int age) {
        super(name, age);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public void introduce() {
        System.out.println("Student{id=" + id + ", name='" + getName() + "', age=" + getAge() + "}");
    }
}
