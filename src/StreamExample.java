import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return this.name + " is " + this.age + " years old";
    }
}

class StreamExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        //filter only even numbers
        System.out.println("Even numbers: ");
        list.stream().filter(num -> num % 2 == 0).forEach(System.out::println);
        System.out.println();

        //print squares
        System.out.println("Squares: ");
        list.stream().map(num -> num * num).forEach(System.out::println);
        System.out.println();

        //odd numbers to cubes
        System.out.println("Cubes of odd numbers: ");
        list.stream().filter(num -> num % 2 != 0).map(num -> num * num * num).forEach(System.out::println);
        System.out.println();

        //sum of list
        System.out.println("Sum of list: ");
        System.out.println(list.stream().reduce(0, (sum, num) -> sum + num));
        System.out.println();

        //even list
        System.out.println("List of even numbers: ");
        System.out.println(list.stream().filter(num -> num % 2 == 0).collect(Collectors.toList()));
        System.out.println();

        List<List<Integer>> list2 = Arrays.asList(
            Arrays.asList(1, 2, 3),
            Arrays.asList(4, 5, 6),
            Arrays.asList(7, 8, 9)
        );

        System.out.println("Flattened list: ");
        System.out.println(list2.stream().flatMap(List::stream).collect(Collectors.toList()));
        System.out.println();

        System.out.println("Grouping odd and even: ");
        System.out.println(list.stream().collect(Collectors.groupingBy(num -> num % 2)));
        System.out.println();

        List<Person> people = Arrays.asList(
            new Person("a", 10),
            new Person("b", 50),
            new Person("c", 34),
            new Person("d", 22),
            new Person("e", 2),
            new Person("f", 84)
        );
        
        System.out.println("People older than 25");
        people.stream().filter(person -> person.age > 25).forEach(person -> System.out.println(person.name));
        System.out.println();

        System.out.println("Oldest Person: ");
        System.out.println(people.stream().max((person1, person2) -> Integer.compare(person1.age, person2.age)).get());

    }
}
