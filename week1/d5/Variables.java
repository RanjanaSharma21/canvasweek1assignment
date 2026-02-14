package org.example.week1.d5;

public class Variables {
    static void main() {


        /* Step 1:
        Inside the main method, declare variables using different ways to store the following student information:

        String firstName
        String lastName
        String city
        String state
        String phoneNumber
         */

        String firstName;
        String lastName = "Sharma";
        String city = lastName;
        String state = "ON";
        String phoneNumber = "123-456-7890";


        // Step 2: Assign values and print them:

        firstName="Ranjana";

        System.out.println("Printing with originally assigned values");
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(city);
        System.out.println(state);
        System.out.println(phoneNumber);


        // Step 3: Update and print values:
        /* Change the values of the city, state, and phoneNumber variables.
           Print the updated value
        */

        city = "Toronto";
        state = "Ontario";
        phoneNumber = "437-230-7979";

        System.out.println("Printing with updated values");
        System.out.println();    // Leaving a blank line before printing updated values.
        System.out.println();    // Leaving a second blank line before printing updated values.
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(city);
        System.out.println(state);
        System.out.println(phoneNumber);



    }
}
