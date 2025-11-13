package library;

public class LibraryTest {
    public static void main(String[] args) {
        Book book = new Book("Java Basics", "James Gosling");
        Member member = new Member("Alice", 101);
        member.borrowBook(book);
        member.returnBook(book);
    }
}
