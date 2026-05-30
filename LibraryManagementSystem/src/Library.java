import java.util.*;

public class Library {

    private Map<String, Book> inventory = new HashMap<>();
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {

        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void addBook(Book book) {

        inventory.put(book.getIsbn(), book);

        System.out.println("Book added: " + book.getTitle());
    }

    public void removeBook(String isbn) {

        inventory.remove(isbn);

        System.out.println("Book removed");
    }

    public void searchByTitle(String title) {

        for (Book book : inventory.values()) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                System.out.println(book);
            }
        }
    }

    public void searchByAuthor(String author) {

        for (Book book : inventory.values()) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(book);
            }
        }
    }

    public void searchByISBN(String isbn) {

        if (inventory.containsKey(isbn)) {
            System.out.println(inventory.get(isbn));
        } else {
            System.out.println("Book not found");
        }
    }

    public void checkoutBook(String isbn, Patron patron) {

        Book book = inventory.get(isbn);

        if (book != null && book.isAvailable()) {

            book.borrowBook();

            patron.addBorrowedBook(book);

            System.out.println(
                    patron.getName() +
                    " borrowed " +
                    book.getTitle()
            );

            notifyObservers("Book borrowed: " + book.getTitle());

        } else {
            System.out.println("Book unavailable");
        }
    }

    public void returnBook(String isbn) {

        Book book = inventory.get(isbn);

        if (book != null) {

            book.returnBook();

            System.out.println(book.getTitle() + " returned");

            notifyObservers("Book returned: " + book.getTitle());
        }
    }

    public void showInventory() {

        System.out.println("\nLibrary Inventory");

        for (Book book : inventory.values()) {
            System.out.println(book);
        }
    }
}