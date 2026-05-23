package com.example.parsers2

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import java.io.IOException

// Changing from AppCompatActivity() to Activity() fixes the unresolved appcompat errors
class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Links your layout file
        setContentView(R.layout.display_books)

        val listView = findViewById<ListView>(R.id.bookListView)
        var bookList: List<Book>? = null

        try {
            // 1. Open the XML file from the assets folder using InputStream
            val inputStream = assets.open("books.xml")

            // 2. Initialize your custom parser and process the stream
            val handler = XmlPullParserHandler()
            bookList = handler.parse(inputStream)

            inputStream.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }

        // 3. Bind the parsed book list data to the ListView UI component
        if (bookList != null) {
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                bookList
            )
            listView.adapter = adapter
        }
    }
}