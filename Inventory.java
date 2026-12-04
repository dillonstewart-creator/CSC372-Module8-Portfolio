import java.util.ArrayList;
import java.util.Locale;

public class Inventory {
    private final ArrayList<Book> mainInventory = new ArrayList<>();
    private final ArrayList<Book> lendingInventory = new ArrayList<>();

    private Book findById(ArrayList<Book> books, int id) {
        for (Book book : books) {
            if (book.getId() == id) return book;
        }
        return null;
    }

    public void addBook(int id, String title, String author, String isbn, int pages) {
        if (findById(mainInventory, id) != null ||
                findById(lendingInventory, id) != null) {
            System.out.println("Book ID already exists.");
            return;
        }
        mainInventory.add(new Book(id, title, author, isbn, pages));
        System.out.println("Book added to the library.");
    }

    public void borrowBook(int id) {
        Book book = findById(mainInventory, id);
        if (book != null) {
            mainInventory.remove(book);
            lendingInventory.add(book);
            System.out.println("Book successfully borrowed.");
        } else if (findById(lendingInventory, id) != null) {
            System.out.println("Book is already borrowed.");
        } else {
            System.out.println("Book not found.");
        }
    }

    public void returnBook(int id) {
        Book book = findById(lendingInventory, id);
        if (book == null) {
            System.out.println("Book is not in the lending inventory.");
            return;
        }
        lendingInventory.remove(book);
        mainInventory.add(book);
        System.out.println("Book successfully returned.");
    }

    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> matches = new ArrayList<>();
        String query = title.toLowerCase(Locale.ROOT);
        for (Book book : mainInventory) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(query)) {
                matches.add(book);
            }
        }
        return matches;
    }

    public int getMainInventoryCount() { return mainInventory.size(); }
    public int getLendingInventoryCount() { return lendingInventory.size(); }

    public int getAvailableQuantity(String isbn) {
        int quantity = 0;
        for (Book book : mainInventory) {
            if (book.getIsbn().equals(isbn)) quantity++;
        }
        return quantity;
    }

    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books currently available.");
        }
        for (Book book : mainInventory) {
            book.printBookInfo();
            System.out.println("Available copies (ISBN): " + getAvailableQuantity(book.getIsbn()));
        }
        System.out.println("Available books: " + getMainInventoryCount());
        System.out.println("Borrowed books: " + getLendingInventoryCount());
        System.out.println("Total books: " + (getMainInventoryCount() + getLendingInventoryCount()));
    }
}
