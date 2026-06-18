

package louis.corsework1;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


/**
 * @author STUDENT
 */
public class Library {

   

    private static class memberId {

        public memberId() {
        }
    }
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

        public void lendBook(String memberId, String isbn) {
            Book book = findBook(isbn);
            if (book != null && book.available()) {

                Member member = findMember(memberId);
                if (member != null) {
                    
                    Loan loan = new Loan(member, book,14); // Set due date as  needed
                    
                    member.addLoan(loan);
                    book.borrow();
                    System.out.println("Book lent successfully.");
                }
            } else {
                System.out.println("Book is not available");
            }
        }

        public void returnBook(String isbn) {
            Book book = findBook(isbn);
            if (book != null) {
                book.returnBook();
                //logic to remove loan from the member
            }
        }

        public Book FindBook(String title) {
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
            return null;
        }
        private Member findMember( String memberId){
            for(Member member:members){
                if(member.equals(member.getMemberId())){                
                    return member;
                }
            }
            return null;
        }
        public void displayStatus(){
            System.out.println("===System Status Cores===");
            System.out.println("Books registered:");
            for(Book book:books)System.out.println(""+book);
            System.out.println("Active Members:");
            for(Member member:members)System.out.println(","+member);
            System.out.println("===============\n");
        }

        private Book findBook(String bn) {
          for (Book book:books){
              if(book.getISBN().equals(bn)){
                  return book;
              }
          } 
          return null;
        }
        

    }

