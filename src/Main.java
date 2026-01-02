import models.Person;
import models.Student;
import models.Employee;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("Kim", "Taehyung", "Singer", 500000 ));
        people.add(new Student("Ansar", "Adambay", 1.90));
        people.add(new Student("Adiya", "Ashim", 3.56));
        people.add(new Employee("Peter", "Kavinsky", "Manager", 150361.25));
        people.add(new Student("Sofia", "Nikolaevna", 2.67));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            System.out.println(person + " earns " +  String.format("%.2f", person.getPaymentAmount()) + " tenge");
        }
    }
}
