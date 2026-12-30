
package lms;

import lms.service.Library;
import lms.model.*;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        // ------ Week 04 ------
        Book book = new Book("B001","Clean Code", "Robert Martin");
        DVD dvd = new DVD("D001","Introduction to Algorithms", 30);
        Magazine magazine = new Magazine("M001","Software Weekly",02);

        Member student = new Student("Stu001","Nadeesha Perera");
        Member staff = new Staff("Sta001","Mr. Kasun Silva");

        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);

        library.addMember(student);
        library.addMember(staff);

        //Late fees
        System.out.println("--- Late fees if 3 day(s) late ---");
        System.out.println(
                book.getTitle() + " : "+book.calculateLateFee(3)
        );
        System.out.println(
                dvd.getTitle() +" : " + dvd.calculateLateFee(3)
        );
        System.out.println(
                magazine.getTitle()+ " : "+magazine.calculateLateFee(3)
        );

        //Loans
        System.out.println("--- Loans ---");
        library.lend(book,student);
        library.lend(book,staff);

        library.lend(dvd,staff);
        library.lend(magazine,staff);

        System.out.println("-- Reservations --");
        library.reserveIfPossible(book, staff);
        library.reserveIfPossible(dvd, staff);

        System.out.println("--- Members ranked by activity ---");
        library.printMembersByActivity();
    }
}
