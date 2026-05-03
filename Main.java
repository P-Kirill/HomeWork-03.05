public class Main {
    public static void main(String[] args) {
        Book book = new Book(
                "Горе от ума",
                1825,
                "Александр Сергеевич Грибоедов",
                288);
        System.out.println(book.isBig());
        System.out.println(book.matches("Горе"));
        System.out.println(book.matches("Александр"));
        System.out.println(book.estimatePrice());
    }
}
