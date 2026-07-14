// Book.java
public class Book{
    private String isbn;
    private String Title;
    private String authorName;
    private double price;
    private int availableQuantity;
    public Book(){}
    public Book(String isbn,String Title,String authorName,double price,int availableQuantity){
        this.isbn=isbn;
        this.Title=Title;
        this.authorName=authorName;
        this.price=price;
        this.availableQuantity=availableQuantity;
    }
    public void setIsbn(String isbn){
        this.isbn=isbn;
    }
    public void setTitle(String Title){
        this.Title = Title;
    }
    public void setAuthorName(String authorName){
        this.authorName=authorName;
    }
    public void setPrice(double price){
        this.price=price;
    }
    public void setAvailableQuantity(int availableQuantity){
        this.availableQuantity=availableQuantity;
    }
    public String getIsbn(){
        return isbn;
    }
    public String getTitle(){
        return Title;
    }
    public String getAuthorName(){
        return authorName;
    }
    public double getPrice(){
        return price;
    }
    public int getAvailableQuantity(){
        return availableQuantity;
    }
    public void addQuantity(int amount){
        availableQuantity +=amount;
    }
    public void sellQuantity(int amount){
        if(amount <=availableQuantity){
            availableQuantity-=amount;
        }
        else{
            System.out.println("not enough quantity to sell.");
        }
    }
    public void showDetails(){
        System.out.println("Isbn:"+isbn);
        System.out.println("Book title:"+Title);
        System.out.println("Author:"+authorName);
        System.out.println("Price:"+price);
        System.out.println("Quantity:"+availableQuantity);
    }
}