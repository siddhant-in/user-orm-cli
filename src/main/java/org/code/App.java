package org.code;

import org.code.dao.UserDao;
import org.code.dao.UserDaoImpl;
import org.code.entity.User;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UserDao userDao = new UserDaoImpl();
        int choice;

        do {
            System.out.println("\n1. Add User");
            System.out.println("2. Remove User");
            System.out.println("3. Get User");
            System.out.println("4. Update User");
            System.out.println("5. Get All Users");
            System.out.println("6. Exit Program");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("Enter First Name: ");
                        String firstName = input.nextLine();
                        System.out.println("Enter Last Name: ");
                        String lastName = input.nextLine();
                        System.out.println("Enter Email: ");
                        String email = input.nextLine();

                        User user = new User();
                        user.setFirstName(firstName);
                        user.setLastName(lastName);
                        user.setEmail(email);

                        userDao.save(user);
                        System.out.println("User successfully added!");
                        break;
                    case 2:
                        System.out.println("Enter User ID: ");
                        Long removeId = input.nextLong();
                        input.nextLine();
                        if (userDao.deleteById(removeId)) {
                            System.out.println("User successfully removed!");
                        } else {
                            System.out.println("User with ID " + removeId + " does not exist.");
                        }
                        break;

                    case 3:
                        System.out.println("Enter User ID: ");
                        Long getId = input.nextLong();
                        input.nextLine();

                        User found = userDao.findById(getId);
                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("User with ID " + getId + " does not exist.");
                        }
                        break;
                    case 4:
                        System.out.println("Enter User ID to update: ");
                        Long updateId = input.nextLong();
                        input.nextLine();
                        System.out.println("Enter New First Name: ");
                        String newFirstName = input.nextLine();
                        System.out.println("Enter New Last Name: ");
                        String newLastName = input.nextLine();
                        System.out.println("Enter New Email: ");
                        String newEmail = input.nextLine();

                        if (userDao.update(updateId, newFirstName, newLastName, newEmail)) {
                            System.out.println("User successfully updated!");
                        } else {
                            System.out.println("User with ID " + updateId + " does not exist.");
                        }
                        break;
                    case 5:
                        List<User> users = userDao.findAll();
                        if (users.isEmpty()) {
                            System.out.println("No users found!");
                        } else {
                            System.out.println("List of users successfully");

                            for (User u : users) {
                                System.out.println(u);
                            }
                        }
                        break;
                    case 6:
                        System.out.println("Exiting Program.....?");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 6);
    }
}
