
import java.util.*;
import java.lang.*;

class Person {
    String name = "Ali";

    public String toString() {
        return "Person name: " + name;
    }
}

public class ObjectDemo {
    public static void main(String[] args) {
        Person p = new Person();
        System.out.println(p.toString()); // Person name: Ali
    }
}
