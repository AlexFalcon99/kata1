package software.ulpgc;

import java.time.LocalDate;

public class Main {
    static void main(String[] args) {
        Person person = new Person("Alex", LocalDate.of(2006, 04, 15));
        System.out.println(person.getName() + " tiene " + person.age() + " años.");
    }


}
