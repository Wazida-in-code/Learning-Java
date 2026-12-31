import java.util.ArrayList;
import java.util.Scanner;

public class project_example {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter book title: ");
                    String title = input.nextLine();

                    System.out.print("Enter author name: ");
                    String author = input.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter book ID: ");
                    int searchId = input.nextInt();
                    input.nextLine();
                    library.searchBook(searchId);
                    break;

                case 4:
                    System.out.print("Enter book ID: ");
                    int deleteId = input.nextInt();
                    input.nextLine();
                    library.deleteBook(deleteId);
                    break;

                case 0:
                    System.out.println("Thank you for using the Library System!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static class Book {
        int id;
        String title;
        String author;

        Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
        }
    }

    static class Library {
        private final ArrayList<Book> books = new ArrayList<>();

        void addBook(Book book) {
            books.add(book);
            System.out.println("Book added successfully!");
        }

        void viewBooks() {
            if (books.isEmpty()) {
                System.out.println("No books available.");
                return;
            }

            for (Book book : books) {
                System.out.println("ID: " + book.id
                        + ", Title: " + book.title
                        + ", Author: " + book.author);
            }
        }

        void searchBook(int id) {
            for (Book book : books) {
                if (book.id == id) {
                    System.out.println("Book found - ID: " + book.id
                            + ", Title: " + book.title
                            + ", Author: " + book.author);
                    return;
                }
            }
            System.out.println("Book not found!");
        }

        void deleteBook(int id) {
            for (Book book : books) {
                if (book.id == id) {
                    books.remove(book);
                    System.out.println("Book deleted successfully!");
                    return;
                }
            }
            System.out.println("Book not found!");
        }
    }
}
