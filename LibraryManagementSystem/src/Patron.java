import java.util.ArrayList;
import java.util.List;

public class Patron {

    private String name;
    private List<Book> borrowingHistory = new ArrayList<>();

    public Patron(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addBorrowedBook(Book book) {
        borrowingHistory.add(book);
    }

    public void showHistory() {

        System.out.println("\nBorrowing History for " + name);

        for (Book book : borrowingHistory) {
            System.out.println(book.getTitle());
        }
    }
}