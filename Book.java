public class Book {
    String title;
    int releaseYear;
    String author;
    int pages;

    public Book(String title, int releaseYear, String author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public boolean matches(String word) {
        return title.contains(word) || author.contains(word);
    }

    public boolean isBig() {
        return pages > 500;
    }

    public int estimatePrice() {
        int price = 3 * pages;
        return Math.max(250, price);
    }
}
