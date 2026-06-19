public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library();

        // 1. Create Books
        Book b1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("978-0132350884", "Clean Code"); // Uses overloaded constructor
        Book b3 = new Book("978-0134494166", "Design Patterns", "Gang of Four");
        lib.addBook(b1); lib.addBook(b2); lib.addBook(b3);

        // 2. Create Members
        Member m1 = new Member("M001", "Alice");
        Member m2 = new Member("M002", "Bob");
        lib.registerMember(m1); lib.registerMember(m2);

        // Print initial state
        System.out.println("=== INITIAL STATE ===");
        lib.displayStatus();

        // 3. Execute Operations
        System.out.println("=== TRANSACTION LOG ===");
        lib.lendBook("978-0134685991", "M001"); // Alice borrows Effective Java
        lib.lendBook("978-0132350884", "M002"); // Bob borrows Clean Code

        // Attempting a rejected operation (Double borrowing same book)
        lib.lendBook("978-0134685991", "M002"); // Bob tries to borrow Effective Java (Should reject!)

        // Return a book
        lib.returnBook("978-0134685991");

        // Print final state
        System.out.println("\n=== FINAL STATE ===");
        lib.displayStatus();
    }
}
