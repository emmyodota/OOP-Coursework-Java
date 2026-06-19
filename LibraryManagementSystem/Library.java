import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    // Business rule: lendBook handles the verification gracefully
    public boolean lendBook(String isbn, String memberId) {
        Book targetBook = null;
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                targetBook = b;
                break;
            }
        }

        Member targetMember = null;
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                targetMember = m;
                break;
            }
        }

        if (targetBook == null || targetMember == null) {
            System.out.println("❌ Lend Failed: Invalid Book ISBN or Member ID.");
            return false;
        }

        // ENFORCING BUSINESS RULE: At most one active loan
        if (!targetBook.isAvailable()) {
            System.out.println("❌ Lend Rejected: '" + targetBook.getTitle() + "' is already currently on loan!");
            return false;
        }

        // Create Loan
        LocalDate today = LocalDate.now();
        LocalDate due = today.plusDays(14); // 2-week loan period
        Loan loan = new Loan(targetMember, targetBook, today, due);

        // Update states
        targetBook.setAvailable(false);
        targetMember.addLoan(loan);
        System.out.println("✅ Success: Lent '" + targetBook.getTitle() + "' to " + targetMember.getName());
        return true;
    }

    public boolean returnBook(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                if (b.isAvailable()) {
                    System.out.println("⚠️ Book is already marked inside the library.");
                    return false;
                }

                // Find loan in members tracking
                for (Member m : members) {
                    for (Loan l : m.getCurrentLoans()) {
                        if (l.getBook().getIsbn().equals(isbn)) {
                            m.removeLoan(l);
                            b.setAvailable(true);
                            System.out.println("✅ Success: Returned '" + b.getTitle() + "' from " + m.getName());
                            return true;
                        }
                    }
                }
            }
        }
        System.out.println("❌ Error: Book reference not found.");
        return false;
    }

    public void displayStatus() {
        System.out.println("\n--- Current Library Status ---");
        System.out.println("Books in Catalog:");
        for (Book b : books) System.out.println("  " + b);
        System.out.println("Registered Members:");
        for (Member m : members) System.out.println("  " + m);
        System.out.println("---\n");
    }
}
