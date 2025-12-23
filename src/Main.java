public class Main {
    public static void main(String[] args) {

        Person person1 = new Person();
        person1.setName("Rashid");
        person1.setAge(21);
        person1.setWork("programmer");
        person1.setSalary(80000);
        person1.setPhonePrice(25000);

        Person person2 = new Person();
        person2.setName("Айбек");
        person2.setAge(18);
        person2.setWork("courier");
        person2.setSalary(55000);
        person2.setPhonePrice(19000);

        Person person3 = new Person();
        person3.setName("Эркин");
        person3.setAge(22);
        person3.setWork("welder");
        person3.setSalary(100000);
        person3.setPhonePrice(23000);

        Person person4 = new Person();
        person4.setName("Бакыт");
        person4.setAge(26);
        person4.setWork("farmer");
        person4.setSalary(60000);
        person4.setPhonePrice(16000);

        Person person5 = new Person();
        person5.setName("Үсөн");
        person5.setAge(19);
        person5.setWork("salesman");
        person5.setSalary(30000);
        person5.setPhonePrice(20000);

        Person[] people = {person1,person2,person3,person4,person5};

        System.out.println("-----все пользователи  -----");
        for (Person person: people){
            System.out.println(person);
        }

        Person maxSalaryPerson = people[0];
        Person minSalaryPerson = people[0];
        Person expensivePhone = people[0];

        for (int i = 0; i < people.length; i++) {
            if (people[i].getSalary()>maxSalaryPerson.getSalary()){
                minSalaryPerson=people[i];
            }
            if (people[i].getSalary()<minSalaryPerson.getSalary()){
                minSalaryPerson=people[i];
            }
            if (people[i].getPhonePrice()>expensivePhone.getPhonePrice()){
                expensivePhone=people[i];
            }
        }
        System.out.println("пользователь самым большем зарплатой; "+maxSalaryPerson);
        System.out.println("пользователь самым меньшем зарплатой; "+minSalaryPerson);
        System.out.println("пользователь самым дорогим телефоном; "+expensivePhone);

    }
}