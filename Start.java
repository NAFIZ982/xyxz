// Start.java
public class Start {
    public static void main(String[] args) {
        TextBook tb1 = new TextBook("TB001", "Java", "Alice", 500.0, 10, 12);
        TextBook tb2 = new TextBook("TB002", "DSA", "Bob", 450.0, 8, 11);
        TextBook tb3 = new TextBook("TB003", "Python", "Carol", 400.0, 15, 10);
        TextBook tb4 = new TextBook("TB004", "C++", "Dan", 350.0, 12, 9);
        TextBook tb5 = new TextBook("TB005", "Web Dev", "Eve", 600.0, 9, 11);

        StoryBook sb1 = new StoryBook("SB001", "Hobbit", "Tolkien", 300.0, 7, "Fantasy");
        StoryBook sb2 = new StoryBook("SB002", "Potter", "Rowling", 500.0, 10, "Magic");
        StoryBook sb3 = new StoryBook("SB003", "Maze Runner", "Dashner", 350.0, 6, "Adventure");
        StoryBook sb4 = new StoryBook("SB004", "Sherlock", "Conan", 400.0, 5, "Mystery");
        StoryBook sb5 = new StoryBook("SB005", "Narnia", "Lewis", 450.0, 8, "Fantasy");

        BookShop shop = new BookShop("Readers' Haven");

        shop.insertTextBook(tb1);
        shop.insertTextBook(tb2);
        shop.insertTextBook(tb3);
        shop.insertTextBook(tb4);
        shop.insertTextBook(tb5);

        shop.insertStoryBook(sb1);
        shop.insertStoryBook(sb2);
        shop.insertStoryBook(sb3);
        shop.insertStoryBook(sb4);
        shop.insertStoryBook(sb5);

        System.out.println("All TextBooks:");
        shop.showAllTextBooks();

        System.out.println("All StoryBooks:");
        shop.showAllStoryBooks();

        System.out.println("Searching for TB002:");
        TextBook foundTB = shop.searchTextBook("TB002");
        if (foundTB != null) foundTB.showDetails();

        System.out.println("Removing SB004...");
        shop.removeStoryBook(sb4);

        System.out.println("StoryBooks after removal:");
        shop.showAllStoryBooks();
    }
}