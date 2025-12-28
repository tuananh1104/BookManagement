package BookPackage;

public class Book extends Document {
    private int Year;
    private String Author;
    private double Price;

    public Book() {}

    public Book(int ID, String Name, int Year, String Author, double Price) {
        super(ID, Name);
        this.Year = Year;
        this.Author = Author;
        this.Price = Price;
    }

    public int getYear() {
        return Year;
    }

    public void setYear(int Year) {
        this.Year = Year;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    public double getPrice() {
        return Price;
    }

    public void setPrice(double Price) {
        this.Price = Price;
    }
}
