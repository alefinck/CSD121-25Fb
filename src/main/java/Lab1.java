import java.util.Scanner; // to get input from keyboard
import java.util.ArrayList; // to store a list of data
import java.io.FileWriter; // to write to a file
import java.io.IOException; // to fix file errors

public class Lab1 { // checks if someone is adult (18 or older)
    public static boolean isAdult(int age) {
        return age >= 18;
    }

    public static void main(String[] args) { // scanner to read user input from keyboard
        Scanner input = new Scanner(System.in);

        ArrayList<String> userList = new ArrayList<>(); // list to store user data

        String name; // variables to store name and age
        int age;

        try {
            FileWriter file = new FileWriter("output.txt", true); // create filewriter
            while (true) {
                System.out.print("Enter your name");
                name = input.nextLine(); // get name from user

                if (name.equalsIgnoreCase("exit")) {
                    break; // stop loop if user enters 'exit'
                }

                System.out.print("Enter your age:");
                String ageText = input.nextLine(); // get age data

                try {
                    age = Integer.parseInt(ageText); // try to convert text to a number

                    boolean adult = isAdult(age); // check if person is adult

                    if (adult) { // show message based on age
                        System.out.println(name + ", you're and adult");
                    } else {
                        System.out.println(name + ", you're a minor");
                    }

                    String data = "Name: " + name + ", Age: " + age; // save data to the list
                    userList.add(data);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid Number"); // if user didnt enter a number
                }
            }

            for (String data : userList) {
                file.write(data + "\n"); // write each line to the file
            }

            file.close(); // close file
            System.out.println("Data saved to 'output.txt'.");
        } catch (IOException e) { // catch if there is an error
            System.out.println("Something went wrong");
        }
        input.close(); // close
    }
}