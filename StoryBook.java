// StoryBook.java
public class StoryBook extends Book{
    private String category;
    public StoryBook(){}
    public StoryBook(String isbn,String Title,String authorName,double price,int availableQuantity,String category){
        super(isbn,Title,authorName,price,availableQuantity);
        this.category=category;
    }
    public void setCategory(String category){
        this.category=category;
    }
    public String getCategory(){
        return category;
    }
    public void showDetails(){
        super.showDetails();
        System.out.println("category:"+category);
    }
}