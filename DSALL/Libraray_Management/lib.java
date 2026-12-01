import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Book {
    private String bookID;
    private String Author;
    private String Title;
    private boolean isIssued;
    public Book(String bookID, String author, String title) {
        this.bookID = bookID;
        this.Author = author;
        this.Title = title;
        this.isIssued = false;
    }
    public String getBookID() {
        return bookID;
    }
    public String getAuthor() {
        return Author;
    }
    public String getTitle() {
        return Title;
    }
    public boolean isIssued() {
        return isIssued;
    }

    public boolean issueBook(){
        if(isIssued) return false;
        isIssued = true;
        return true;
    }
    public boolean returnBook(){
        if(!isIssued) return false;
        isIssued = false;
        return false;
    }
    @Override
    public String toString() {
        return "Book [bookID=" + bookID + ", Author=" + Author + ", Title=" + Title + ", isIssued=" + isIssued + "]";
    }
}


class Member{
    private String m_id;
    private String name;
    private int maxBookAllowed;
    private List<Book> rentedBook;
    public Member(String m_id, String name, int maxBookAllowed) {
        this.m_id = m_id;
        this.name = name;
        this.maxBookAllowed = maxBookAllowed;
        this.rentedBook = new ArrayList<>();
    }
    public String getM_id() {
        return m_id;
    }
    public String getName() {
        return name;
    }
    public int getMaxBookAllowed() {
        return maxBookAllowed;
    }
    public List<Book> getRentedBook() {
        return rentedBook;
    }

    public void addBook(Book book){
        rentedBook.add(book);
        System.out.println("Book Successfully Added " + book.getTitle());
    }
    public void returnBook(Book book){
        rentedBook.remove(book);
        System.out.println("You returned " + book.getTitle());
    }
    public boolean canBorrowBook(){
        return rentedBook.size()<maxBookAllowed;
    }
    @Override
    public String toString() {
        return "Member [m_id=" + m_id + ", name=" + name + ", maxBookAllowed=" + maxBookAllowed + ", rentedBook="
                + rentedBook + "]";
    }
}


class Library{
    private final Map<String , Book> bookbyID;
    private final Map<String , Member> memberById;
    public Library() {
        this.bookbyID = new HashMap<>();
        this.memberById = new HashMap<>();
    }

    public void addBook(Book book){
        bookbyID.put(book.getBookID(), book);
        System.out.println("Book added Successfully");
    }
    public void registerMember(Member member){
        memberById.put(member.getM_id(), member);
        System.out.println("Book Added Successfully");
    }

    public void issueBook(String bookId , String m_id){
        Book book = bookbyID.get(bookID);
        Member member = memberById.get(m_id);

        if(book==null){
            System.out.println("No such book exist");
            return;
        }
        if (member==null) {
            System.out.println("No such member exist");
            return;
        }
        if (book.isIssued()) {
            System.out.println("book is already issued " + book.getTitle());
            return;
        }
        if (!book.issueBook()) {
            System.out.println("cant issue book");
            return;
        }
        member.addBook(book);
        System.out.println("book Successfully issued");
    }

    public void returnBook(String book_id , String m_id){
        Book book = bookbyID.get(book_id);
        Member member = memberById.get(m_id);
        
        if(book==null){
            System.out.println("No such book exist");
            return;
        }
        if (member==null) {
            System.out.println("No such member exist");
            return;
        }
        if(!member.getRentedBook().contains(book)){
            System.out.println("this book is not rented by " + member.getM_id());
            return;
        }

        member.returnBook(book);
        System.out.println("Book successfully returned by " + member.getM_id());
    }
    public void displayAllBooks(){
        System.out.println("--->All Library Books<---");
        for (Book book : bookbyID.values()) {
            System.out.println(book);
        }
    }

    public void displayMemberBooks(String m_id){
        Member member = memberById.get(m_id);
        if(member==null){
            System.out.println("no such member exist");
            return;
        }

        System.out.println("Books borrwoed by " + member.getName());
        if(member.getRentedBook().isEmpty()){
            System.out.println("member hasn't rented book yet "+ member.getName());
            return;
        }
        for (Book book : member.getRentedBook()) {
            System.out.println(book);
        }
    }
}

public class lib {
    public static void main(String[] args) {
        Book book1 = new Book("B101", "JK Rowling", "Harry Potter And his Magical Stories");
        Book book2 = new Book("B102", "Akira Toriyama", "Dragon Ballz");

        Member m1 = new Member("m101", "Ved", 2);
        Member m2 = new Member("m102", "Shraddha", 2);

        Library library = new Library();
        library.addBook(book1);
        library.addBook(book2);
        library.registerMember(m1);
        library.registerMember(m2);
        library.issueBook("B101", "m101");
        library.issueBook("B102", "m102");
        library.issueBook("B101", "m101");

        library.displayAllBooks();
        library.displayMemberBooks("m101");
        library.returnBook("B102", "m102");
        library.displayMemberBooks("m102");
        library.displayAllBooks();
        
        
    }    
}
