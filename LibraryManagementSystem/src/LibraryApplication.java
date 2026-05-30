public class LibraryApplication {

    public static void main(String[] args) {

        Library library = new Library();

        library.addObserver(new EmailNotifier());
        library.addObserver(new SMSNotifier());

        Book b1 = new Book(
                "Java Programming",
                "James Gosling",
                "101"
        );

        Book b2 = new Book(
                "Spring Boot",
                "Rod Johnson",
                "102"
        );

        library.addBook(b1);
        library.addBook(b2);

        Patron patron = new Patron("Ajinke");

        library.showInventory();

        library.checkoutBook("101", patron);

        library.showInventory();

        library.returnBook("101");

        patron.showHistory();

        System.out.println("\nSearch By ISBN");
        library.searchByISBN("102");
    }
}