package com.example.parsers2;

import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;


public class XmlPullParserHandler {
    // List container to store all successfully parsed Book objects
    private final List<Book> books = new ArrayList<>();
    // Temporary reference token to hold the book object currently being parsed
    private Book currentBook = null;
    // String variable to store the text content nested between opening and closing tags
    private String text = "";
    public List<Book> getBooks() {
        return books;
    }

    public List<Book> parse(InputStream is) {
        try {
            // Initialize the parser factory instance for creating the pull parser configuration
            XmlPullParserFactory factory = XmlPullParserFactory.newInstance();
            XmlPullParser parser = factory.newPullParser();

            // Assign the incoming stream data and set encoding detection to automatic
            parser.setInput(is, null);

            // Retrieve the initial event state to start loop execution (e.g., START_DOCUMENT)
            int eventType = parser.getEventType();

            // Loop sequentially through every node until the absolute end of the XML document is reached
            while (eventType != XmlPullParser.END_DOCUMENT) {
                // Get the name of the current XML element node tag (e.g., "book", "title")
                String tagName = parser.getName();

                switch (eventType) {
                    // Triggered whenever an opening tag like <book> or <title> is encountered
                    case XmlPullParser.START_TAG:
                        if (tagName.equalsIgnoreCase("book")) {
                            // Instantiate a clean Book instance to store the upcoming nested attribute data
                            currentBook = new Book();
                        }
                        break;

                    // Triggered when raw text character configurations are found between nodes
                    case XmlPullParser.TEXT:
                        // Extract string text and trim extra whitespace or carriage returns safely
                        text = parser.getText().trim();
                        break;

                    // Triggered whenever a closing tag like </book> or </id> is encountered
                    case XmlPullParser.END_TAG:
                        if (currentBook != null) {
                            if (tagName.equalsIgnoreCase("book")) {
                                // Entire book node is finished; commit the object directly to our array container
                                books.add(currentBook);
                            } else if (tagName.equalsIgnoreCase("id")) {
                                // Convert raw string digits to primitive integer value data types
                                currentBook.setId(Integer.parseInt(text));
                            } else if (tagName.equalsIgnoreCase("title")) {
                                currentBook.setTitle(text);
                            } else if (tagName.equalsIgnoreCase("author")) {
                                                               currentBook.addAuthor(text);
                            } else if (tagName.equalsIgnoreCase("price")) {
                                // Parse the decimal string directly into a floating-point data layout format
                                currentBook.setPrice(Float.parseFloat(text));
                            } else if (tagName.equalsIgnoreCase("publication_date")) {
                                currentBook.setPublicationDate(text);
                            } else if (tagName.equalsIgnoreCase("category")) {
                                currentBook.setCategory(text);
                            }
                        }
                        break;

                    default:
                        break;
                }
                // Advance the stream index scanner forward to process the next XML state sequence node
                eventType = parser.next();
            }
        } catch (Exception e) {
            // Print error logging trail tracing details to logcat console if file read structures fail
            e.printStackTrace();
        }

        // Return the final list containing all parsed data records
        return books;
    }
}