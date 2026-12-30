package software.ulpgc;

public class Main {
    static void main(String[] args) {
        Person person = new Person("alex", java.time.LocalDate.of(2006, 04, 15));
        System.out.println(person.getName() + " tiene " + person.age() + " años.");
    }
}
