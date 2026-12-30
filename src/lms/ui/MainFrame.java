package lms.ui;

<<<<<<< Updated upstream
=======
import lms.service.Library;
>>>>>>> Stashed changes
import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
<<<<<<< Updated upstream
import lms.service.Library;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.net.URL;
=======

import javax.swing.*;
        import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
        import java.net.URL;
>>>>>>> Stashed changes

public class MainFrame extends JFrame {

    private final Library library;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[] {"ID", "Title", "Type", "Detail"}, 0);
    private final JTable table = new JTable(tableModel);

    private final JComboBox<String> typeCombo = new JComboBox<>(new String[] {"Book", "DVD", "Magazine"});
    private final JTextField idField = new JTextField(12);
    private final JTextField titleField = new JTextField(12);
    private final JTextField detailField = new JTextField(12);
    private final JButton addButton = new JButton("Add Item");

    private final JButton borrowButton = new JButton("Borrow");
    private final JButton returnButton = new JButton("Return");
    private final JLabel statusLabel = new JLabel(" Ready");

    public MainFrame(Library library) {
        super(" Library Management System");
        this.library = library;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        URL url = getClass().getResource("/lms/assets/Icon.png");
        if (url != null) {
            setIconImage(new ImageIcon(url).getImage());
        }
        setLocationRelativeTo(null);

        add(buildHeading(), BorderLayout.NORTH);
        add(buildFormArea(), BorderLayout.WEST);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildBottomBar(), BorderLayout.SOUTH);

        refreshTable();
    }

    private JLabel buildHeading() {
        JLabel heading = new JLabel("Library Management System", SwingConstants.CENTER);
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 18f));
        heading.setBorder(new EmptyBorder(8, 0, 8, 0));
        return heading;
    }


    private JPanel buildFormArea() {
        JPanel form = new JPanel(new GridLayout(0, 2, 6, 8));
        form.setBorder(BorderFactory.createTitledBorder("New item"));

        form.add(new JLabel("Type:"));
        form.add(typeCombo);
        form.add(new JLabel("ID:"));
        form.add(idField);
        form.add(new JLabel("Title:"));
        form.add(titleField);
        form.add(new JLabel("Detail:"));
        form.add(detailField);
        form.add(new JLabel());
        form.add(addButton);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(new EmptyBorder(0, 8, 8, 8));
        wrapper.add(form, BorderLayout.NORTH);
        return wrapper;
    }

    private JPanel buildBottomBar() {
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttons.add(borrowButton);
        buttons.add(returnButton);

        JPanel bar = new JPanel(new BorderLayout());
        bar.add(statusLabel, BorderLayout.WEST);
        bar.add(buttons, BorderLayout.EAST);
        return bar;
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        for (LibraryItem item : library.getItems()) {
            tableModel.addRow(new Object[] {
                    item.getId(),
                    item.getTitle(),
                    typeOf(item),
                    detailOf(item)
            });
        }
    }

    private String typeOf(LibraryItem item) {
        if (item instanceof Book) return "Book";
        if (item instanceof DVD) return "DVD";
        if (item instanceof Magazine) return "Magazine";
        return "Item";
    }

    private String detailOf(LibraryItem item) {
        if (item instanceof Book book) return book.getAuthor();
        if (item instanceof DVD) return "120 min";
        if (item instanceof Magazine) return "Issue 42";
        return "";
    }
}