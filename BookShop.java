// BookShop.java
public class BookShop{
    private String name;
    private TextBook[] textbook =new TextBook[100];
    private StoryBook[] storybook=new StoryBook[100];

    public BookShop(){}
    public BookShop(String name){
        this.name=name;
    }
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public boolean insertTextBook(TextBook tb){
        for(int i=0;i<textbook.length;i++){
            if(textbook[i]==null){
                textbook[i]=tb;
                return true;
            }
        }
        return false;
    }
    public boolean removeTextBook(TextBook tb){
        for (int i=0;i<textbook.length;i++){
            if(textbook[i]!=null && textbook[i].getIsbn().equals(tb.getIsbn())){
                textbook[i]=null;
                return true;
            }
        }
        return false;
    }
    public TextBook searchTextBook(String isbn){
        for(TextBook tb : textbook){
            if(tb!=null && tb.getIsbn().equals(isbn)){
                return tb;
            }
        }
        return null;
    }
    public void showAllTextBooks(){
        for (TextBook tb : textbook){
            if (tb!=null){
                tb.showDetails();
                System.out.println("----------------------");
            }
        }
    }
    public boolean insertStoryBook(StoryBook sb) {
        for (int i = 0; i < storybook.length; i++) {
            if (storybook[i] == null) {
                storybook[i] = sb;
                return true;
            }
        }
        return false;
    }

    public boolean removeStoryBook(StoryBook sb) {
        for (int i = 0; i < storybook.length; i++) {
            if (storybook[i] != null && storybook[i].getIsbn().equals(sb.getIsbn())) {
                storybook[i] = null;
                return true;
            }
        }
        return false;
    }

    public StoryBook searchStoryBook(String isbn) {
        for (StoryBook sb : storybook) {
            if (sb != null && sb.getIsbn().equals(isbn)) {
                return sb;
            }
        }
        return null;
    }

    public void showAllStoryBooks() {
        for (StoryBook sb : storybook) {
            if (sb != null) {
                sb.showDetails();
                System.out.println("---------------------------");
            }
        }
    }
}