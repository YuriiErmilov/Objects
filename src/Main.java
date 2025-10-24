import java.awt.print.Book;

public class Main {

    public static void main(String[] args) {
        Author author1= new Author("Yurii", "Ermilov");
        Author author2 = new Author("Nastya", "Noscova");

        book book1 = new book("Погоня", author1, 2025);
        book book2 = new book ("Опасность", author2, 2018);


        book2.setYearPublication(2000);
        System.out.println("Книга: " + book1.getTitle() + " от автора " + book1.getAuthor().getName() + " " + book1.getAuthor().getSurname() + " " + book1.getYearPublication() + " года выпуска." );
        System.out.println("Книга: " + book2.getTitle() + " от автора " + book2.getAuthor().getName() + " " + book2.getAuthor().getSurname() + " " + book2.getYearPublication() + " года выпуска." );

    }
}
