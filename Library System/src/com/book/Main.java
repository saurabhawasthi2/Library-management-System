package com.book;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

            Library library = new Library();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n============ Library Menu ============");
                System.out.println("1. Add Book");
                System.out.println("2. Register User");
                System.out.println("3. Show Available Books");
                System.out.println("4. Issue Book");
                System.out.println("5. Return Book");
                System.out.println("7. Show Book Summary");

                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int bookId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        Book book = new Book(bookId, title, author);
                        library.addBook(book);
                        break;

                    case 2:
                        System.out.print("Enter User ID: ");
                        int userId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter User Name: ");
                        String userName = sc.nextLine();

                        User user = new User(userId,userName);
                        library.addUser(user);
                        break;

                    case 3:
                        library.showAvailableBooks();
                        break;

                    case 4:
                        System.out.print("Enter Book ID to issue: ");
                        int issueBookId = sc.nextInt();

                        System.out.print("Enter User ID: ");
                        int issueUserId = sc.nextInt();

                        library.issueBook(issueBookId, issueUserId);
                        break;

                    case 5:
                        System.out.print("Enter User ID to return book: ");
                        int returnUserId = sc.nextInt();

                        library.returnBook(returnUserId);
                        break;

                    case 6:
                        System.out.println(" Exiting... Thank you!");
                        sc.close();
                        System.exit(0);


                    case 7:
                        library.showBookSummary();
                        break;


                    default:
                        System.out.println(" Invalid choice! Please try again.");
                }
            }
        }
}
