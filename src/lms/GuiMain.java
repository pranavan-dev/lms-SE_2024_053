package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Member;
import lms.service.Library;
import lms.ui.MainFrame;

<<<<<<< Updated upstream
import javax.swing.*;
=======
import javax.swing.SwingUtilities;
>>>>>>> Stashed changes

public class GuiMain {

    public static void main(String[] args) {
        Library library = new Library();
        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        library.addItem(new Book("B002", "Refactoring", "Martin Fowler"));
        library.addItem(new DVD("D001", "Introduction to Java",20));
        library.addItem(new Magazine("G001", "Software Weekly",3));

        library.addMember(new Member("M001", "Pranaw",3));
        library.addMember(new Member("M002", "Ronaldo",5));

        SwingUtilities.invokeLater(() -> new MainFrame(library).setVisible(true));
    }
}