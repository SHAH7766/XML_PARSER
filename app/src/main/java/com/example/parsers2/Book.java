package com.example.parsers2; // Make sure this matches your actual package name at the top!

import java.util.ArrayList;
import java.util.List;

public class Book {
    private int id; // [cite: 69]
    private String title; // [cite: 70]
    private List<String> authors = new ArrayList<>(); // Using a list for the bonus nested task [cite: 53, 54]
    private float price; // [cite: 72]
    private String publicationDate; // [cite: 73]
    private String category; // [cite: 74]

    // Getters and Setters [cite: 66]
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<String> getAuthors() { return authors; }
    public void addAuthor(String author) { this.authors.add(author); }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    public String getPublicationDate() { return publicationDate; }
    public void setPublicationDate(String publicationDate) { this.publicationDate = publicationDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() { // [cite: 67]
        // This formats the data cleanly for display inside your layout [cite: 75]
        String authorsStr = String.join(", ", authors);
        return "ID = " + id + "\n" +
                "Title = " + title + "\n" +
                "Author(s) = " + authorsStr + "\n" +
                "Price = $" + price + "\n" +
                "Publication Date = " + publicationDate + "\n" +
                "Category = " + category;
    }
}