
public class Main {
        public static void main(String[] args) {
            Author author1 = new Author("Лев", "Толстой");
            Author author2 = new Author("Федор", "Достоевский");

            Book book1 = new Book("Война и мир", author1, 1869);
            Book book2 = new Book("Преступление и наказание", author2, 1866);

            System.out.println("Информация о книгах до изменения:");
            System.out.println("Книга 1: " + book1.toString());
            System.out.println("Книга 2: " + book2.toString());

            book1.setPublicationYear(1870);

            System.out.println("Информация о книгах после изменения:");
            System.out.println("Книга 1: " + book1.toString());
            System.out.println("Книга 2: " + book2.toString());

            System.out.println();
            System.out.println("=== Тестирование equals ===");
            System.out.println("author1.equals(author1): " + author1.equals(author1));
            System.out.println("author1.equals(author2): " + author1.equals(author2));

            System.out.println();
            System.out.println("=== Тестирование hashCode ===");
            System.out.println("author1.hashCode(): " + author1.hashCode());
            System.out.println("author2.hashCode(): " + author2.hashCode());
            System.out.println("book1.hashCode(): " + book1.hashCode());
            System.out.println("book2.hashCode(): " + book2.hashCode());
            }
        }