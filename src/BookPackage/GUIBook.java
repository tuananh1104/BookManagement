package BookPackage;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class GUIBook extends JFrame {
    private JTextField txtID, txtName, txtAuthor, txtPrice, txtSearch;
    private JComboBox<Integer> cbYear;
    private JButton btnAddBook, btnUpdateBook, btnDeleteBook, btnSearch;
    private JTable table;
    private DefaultTableModel tableModel;
    private BookProcess bp = new BookProcess();

    public GUIBook() {
        setTitle("Book Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input panel (top)
        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("ID:"), gbc);
        txtID = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 0;
        inputPanel.add(txtID, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Name:"), gbc);
        txtName = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 1;
        inputPanel.add(txtName, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Author:"), gbc);
        txtAuthor = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 2;
        inputPanel.add(txtAuthor, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("Price:"), gbc);
        txtPrice = new JTextField(10);
        gbc.gridx = 1;
        gbc.gridy = 3;
        inputPanel.add(txtPrice, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        inputPanel.add(new JLabel("Year:"), gbc);
        cbYear = new JComboBox<>(new Integer[] { 2018, 2019, 2020, 2021, 2022, 2023, 2024 });
        gbc.gridx = 1;
        gbc.gridy = 4;
        inputPanel.add(cbYear, gbc);

        add(inputPanel, BorderLayout.NORTH);

        // Table (center)
        tableModel = new DefaultTableModel(new String[] { "ID", "Name", "Author", "Price", "Year" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Button panel (bottom)
        // Khởi tạo các nút và textfield trước khi add vào panel
        btnAddBook = new JButton("Add Book");
        btnUpdateBook = new JButton("Update Book");
        btnDeleteBook = new JButton("Delete Book");
        txtSearch = new JTextField(15);
        btnSearch = new JButton("Search");
        JLabel lblSearch = new JLabel("Search:");
        JPanel buttonPanel = new JPanel();
        // Ensure all components are initialized before adding
        if (btnAddBook == null || btnUpdateBook == null || btnDeleteBook == null || lblSearch == null
                || txtSearch == null || btnSearch == null) {
            throw new RuntimeException("A button or label is null before adding to buttonPanel");
        }
        buttonPanel.add(btnAddBook);
        buttonPanel.add(btnUpdateBook);
        buttonPanel.add(btnDeleteBook);
        buttonPanel.add(lblSearch);
        buttonPanel.add(txtSearch);
        buttonPanel.add(btnSearch);
        add(buttonPanel, BorderLayout.SOUTH);
        // Add Book
        btnAddBook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtName.getText();
                    int year = (int) cbYear.getSelectedItem();
                    String author = txtAuthor.getText();
                    double price = Double.parseDouble(txtPrice.getText());
                    Book book = new Book(0, name, year, author, price);
                    bp.addBook(book);
                    JOptionPane.showMessageDialog(null, "Book added successfully.");
                    loadBooks();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Delete Book
        btnDeleteBook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtID.getText());
                    bp.deleteBook(id);
                    JOptionPane.showMessageDialog(null, "Book deleted successfully.");
                    loadBooks();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Search Book
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String keyword = txtSearch.getText();
                    java.util.List<Book> books = bp.searchBooks(keyword);
                    tableModel.setRowCount(0);
                    for (Book book : books) {
                        tableModel.addRow(new Object[] { book.getID(), book.getName(), book.getAuthor(),
                                book.getPrice(), book.getYear() });
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Đã add inputPanel và scrollPane ở trên, không lặp lại ở đây nữa

        // bp đã được khai báo là biến thành viên

        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {

                if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                    int selectedRow = table.getSelectedRow();
                    txtID.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtName.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtAuthor.setText(tableModel.getValueAt(selectedRow, 2).toString());
                    txtPrice.setText(tableModel.getValueAt(selectedRow, 3).toString());
                    cbYear.setSelectedItem((Integer) tableModel.getValueAt(selectedRow, 4));
                }
            }
        });

        btnUpdateBook.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtID.getText());
                    String name = txtName.getText();
                    int year = (int) cbYear.getSelectedItem();
                    String author = txtAuthor.getText();
                    double price = Double.parseDouble(txtPrice.getText());

                    Book book = new Book(id, name, year, author, price);
                    bp.updateBook(book);
                    JOptionPane.showMessageDialog(null, "Book updated successfully.");
                    loadBooks();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        loadBooks();
        setVisible(true);
        setLocationRelativeTo(null);
    }

    private void loadBooks() {
        try {
            tableModel.setRowCount(0);
            java.util.List<Book> books = bp.searchBooks("");
            for (Book book : books) {
                tableModel.addRow(new Object[] { book.getID(), book.getName(), book.getAuthor(), book.getPrice(),
                        book.getYear() });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error loading books: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error loading books: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUIBook());
    }
}
