import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                try {
                    int choice = readInt(scanner, "Select an option: ");
                    switch (choice) {
                        case 1:
                            addBook(scanner, inventory);
                            break;
                        case 2:
                            inventory.borrowBook(readInt(scanner, "Book ID: "));
                            break;
                        case 3:
                            inventory.returnBook(readInt(scanner, "Book ID: "));
                            break;
                        case 4:
                            searchBooks(scanner, inventory);
                            break;
                        case 5:
                            inventory.printAll();
                            break;
                        case 6:
                            running = false;
                            System.out.println("Exiting the program. Goodbye!");
                            break;
                        default:
                            System.out.println("Invalid option. Select 1 through 6.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a whole number.");
                } catch (java.util.NoSuchElementException e) {
                    System.out.println("Input ended. Exiting the program.");
                    running = false;
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Basic Library System =====");
        System.out.println("1. Add Book       3. Return Book       5. Print All Books");
        System.out.println("2. Borrow Book    4. Search by Title   6. Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        return Integer.parseInt(readText(scanner, prompt));
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void addBook(Scanner scanner, Inventory inventory) {
        int id = readInt(scanner, "Book ID: ");
        String title = readText(scanner, "Title: ");
        String author = readText(scanner, "Author: ");
        String isbn = readText(scanner, "ISBN: ");
        int pages = readInt(scanner, "Number of pages: ");
        if (id <= 0 || pages <= 0 || title.isEmpty() || author.isEmpty() || isbn.isEmpty()) {
            System.out.println("Invalid book details. Book was not added.");
            return;
        }
        inventory.addBook(id, title, author, isbn, pages);
    }

    private static void searchBooks(Scanner scanner, Inventory inventory) {
        String title = readText(scanner, "Enter full or partial title: ");
        ArrayList<Book> matches = inventory.searchByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("No matching book found.");
        } else {
            for (Book book : matches) book.printBookInfo();
            System.out.println("Matching books: " + matches.size());
        }
    }
}
