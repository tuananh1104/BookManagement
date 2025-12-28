package BookPackage;

import java.sql.*;

public class BookProcess {
    public void addBook(Book book) throws SQLException {
        String query = "INSERT INTO tbbook (Name, Year, Author, Price) VALUES (?, ?, ?, ?)";
        try (Connection con = getCon();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, book.getName());
            ps.setInt(2, book.getYear());
            ps.setString(3, book.getAuthor());
            ps.setDouble(4, book.getPrice());
            ps.executeUpdate();
        }
    }

    public void deleteBook(int id) throws SQLException {
        String query = "DELETE FROM tbbook WHERE ID = ?";
        try (Connection con = getCon();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public java.util.List<Book> searchBooks(String keyword) throws SQLException {
        java.util.List<Book> result = new java.util.ArrayList<>();
        String query = "SELECT * FROM tbbook WHERE Name LIKE ? OR Author LIKE ?";
        try (Connection con = getCon();
                PreparedStatement ps = con.prepareStatement(query)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                result.add(new Book(
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getInt("Year"),
                        rs.getString("Author"),
                        rs.getDouble("Price")));
            }
        }
        return result;
    }

    private Connection getCon() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/bookdb?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "123456";
        return DriverManager.getConnection(url, user, password);
    }

    public Book getBookbyID(int ID) throws SQLException {
        String query = "SELECT * FROM tbbook WHERE ID = ?";
        try (Connection con = getCon();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, ID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Book(
                        rs.getInt("ID"),
                        rs.getString("Name"),
                        rs.getInt("Year"),
                        rs.getString("Author"),
                        rs.getDouble("Price"));
            }
        }
        return null;
    }

    public void updateBook(Book book) throws SQLException {
        String query = "UPDATE tbbook SET Name = ?, Year = ?, Author = ?, Price = ? WHERE ID = ?";
        try (Connection con = getCon();
                PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, book.getName());
            ps.setInt(2, book.getYear());
            ps.setString(3, book.getAuthor());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, book.getID());
            ps.executeUpdate();
        }
    }
}
