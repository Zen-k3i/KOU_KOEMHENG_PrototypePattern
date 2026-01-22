package PrototypePattern;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Customer defaultPrototype = new Customer(
                "DEFAULT",
                "Unknown",
                "Unknown",
                "guest",
                "guest@email.com",
                "000000000",
                "N/A",
                "N/A",
                "Cambodia",
                "Unknown",
                "N/A",
                true,
                "REGULAR",
                LocalDateTime.now().toString(),
                "SYSTEM",
                "SYSTEM",
                LocalDateTime.now(),
                null,
                "DIRECT",
                "Phone"
        );

        Customer customer1 = (Customer) defaultPrototype.clone();
        customer1.setCustomerId("C001");
        customer1.setFirstName("Kimheng");
        customer1.setLastName("Lim");
        customer1.setUsername("kimheng01");
        customer1.setEmail("kimheng@email.com");
        customer1.setPhoneNumber("012345678");
        customer1.setAddress("Street 123");
        customer1.setCity("Phnom Penh");
        customer1.setGender("Male");
        customer1.setDateOfBirth("2005-05-12");

        Customer customer2 = (Customer) defaultPrototype.clone();
        customer2.setCustomerId("C002");
        customer2.setFirstName("Sophea");
        customer2.setLastName("Chea");
        customer2.setUsername("sophea01");
        customer2.setEmail("sophea@email.com");
        customer2.setPhoneNumber("098765432");
        customer2.setAddress("Street 456");
        customer2.setCity("Siem Reap");
        customer2.setGender("Female");
        customer2.setDateOfBirth("2004-08-21");


        Customer customer3 = (Customer) defaultPrototype.clone();
        customer3.setCustomerId("C003");
        customer3.setFirstName("Rithy");
        customer3.setLastName("Nary");
        customer3.setUsername("rithy01");
        customer3.setEmail("rithy@email.com");
        customer3.setPhoneNumber("011223344");
        customer3.setAddress("Street 789");
        customer3.setCity("Battambang");
        customer3.setGender("Male");
        customer3.setDateOfBirth("2003-12-10");

        Customer customer4 = (Customer) defaultPrototype.clone();
        customer4.setCustomerId("C004");
        customer4.setFirstName("Chenda");
        customer4.setLastName("Sok");
        customer4.setUsername("chenda01");
        customer4.setEmail("chenda@email.com");
        customer4.setPhoneNumber("017112233");
        customer4.setAddress("Street 101");
        customer4.setCity("Kampong Cham");
        customer4.setGender("Female");
        customer4.setDateOfBirth("2006-03-15");

        Customer customer5 = (Customer) defaultPrototype.clone();
        customer5.setCustomerId("C005");
        customer5.setFirstName("Vannak");
        customer5.setLastName("Chea");
        customer5.setUsername("vannak01");
        customer5.setEmail("vannak@email.com");
        customer5.setPhoneNumber("015445566");
        customer5.setAddress("Street 202");
        customer5.setCity("Takeo");
        customer5.setGender("Male");
        customer5.setDateOfBirth("2005-11-27");

        System.out.println(customer1);
        System.out.println(customer2);
        System.out.println(customer3);
        System.out.println(customer4);
        System.out.println(customer5);

    }
}
