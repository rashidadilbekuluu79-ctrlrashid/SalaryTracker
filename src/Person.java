public class Person {
    private String name;
    private int age;
    private String work;
    private double salary;
    private double phonePrice;

    public Person() {
    }

    public Person(String name, int age, String work, double salary, double phonePrice) {
        this.name = name;
        this.age = age;
        this.work = work;
        this.salary = salary;
        this.phonePrice = phonePrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getPhonePrice() {
        return phonePrice;
    }

    public void setPhonePrice(double phonePrice) {
        this.phonePrice = phonePrice;
    }

    @Override
    public String toString() {
        return "Person " +
                "\nname='" + name +
                "\nage=" + age +
                "\nwork='" + work +
                "\nsalary=" + salary +
                "\nphonePrice=" + phonePrice + "\n";
    }
}
