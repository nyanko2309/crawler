import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class crawler
{

    public static void main(String[] args) throws IOException, JAXBException {
        Database obj = new Database();
        Database list = new Database();
        scroller scroller=new scroller();
        String searchQuery = "חלב";  // Input for the search

        shufersal(obj, searchQuery,scroller);
        //shuk(obj, searchQuery);

    }

    public static void shufersal(Database obj, String searchQuery,scroller scroller) throws IOException {

        String url = "https://www.shufersal.co.il/online/he/search?text=" + searchQuery;

        scroller.scrollDown(url)git;
        // Connect to the website and parse the HTML
        Document doc = Jsoup.parse(scroller.getPageSource());

        Elements products = doc.select("li.tileBlock.miglog-prod");


        // Loop through the selected product elements
        for (Element product : products) {
            String productName = product.attr("data-product-name");
            String productPrice = product.attr("data-product-price");


            obj.additem(productName, productPrice, "supersal");
        }
        obj.printArray();

    }


    public static void rami(Database obj, String searchQuery) throws IOException {

        String url = "https://www.rami-levy.co.il/he/online/search?q=" + searchQuery;

        // Connect to the website and parse the HTML
        Document doc = Jsoup.connect(url).get();
        // Select the div with the pagination data
        Element paginationDiv = doc.selectFirst("div.js-miglog-pagination");

        if (paginationDiv != null) {
            // Get the current value of data-page and print it
            String currentPage = paginationDiv.attr("data-page");
            System.out.println("Current Page: " + currentPage);

            // Modify the data-page attribute from 0 to 1
            paginationDiv.attr("data-page", "1");

            // Print the new value to verify the change
            System.out.println("New Page: " + paginationDiv.attr("data-page"));
        } else {
            System.out.println("Pagination div not found.");
        }

        // Select the product elements
        Elements products = doc.select("li.tileBlock.miglog-prod");


        // Loop through the selected product elements
        for (Element product : products) {
            String productName = product.attr("data-product-name");
            String productPrice = product.attr("data-product-price");


            obj.additem(productName, productPrice, "rami");
        }
        obj.printArray();

    }


    public static void viktory(Database obj, String searchQuery) throws IOException {

        String url = "https://www.victoryonline.co.il/search/" + searchQuery;

        // Connect to the website and parse the HTML
        Document doc = Jsoup.connect(url).get();
        // Select the div with the pagination data
        Element paginationDiv = doc.selectFirst("div.js-miglog-pagination");

        if (paginationDiv != null) {


            // Select the product elements
            Elements products = doc.select("li.tileBlock.miglog-prod");


            // Loop through the selected product elements
            for (Element product : products) {
                String productName = product.attr("data-product-name");
                String productPrice = product.attr("data-product-price");


                obj.additem(productName, productPrice, "rami");
            }
            obj.printArray();

        }
    }

    public static void shuk(Database obj, String searchQuery) throws IOException {
        String url = "https://www.mck.co.il/search/" + searchQuery;

        // Connect to the website and parse the HTML
        Document doc = Jsoup.connect(url).get();
        System.out.println(doc.body().html());

        // Select the product elements (the outer div with class "product-item clickable")
        Elements products = doc.select("div.item.product");
        System.out.println(products.size());
        // Loop through the selected product elements
        for (Element product : products) {
            System.out.println("1");

            // Extract the product name from the div with class "name"
            Element nameElement = product.selectFirst("div.name");
            String productName = nameElement != null ? nameElement.text() : "Unknown Product";

            // Extract the price from the span with class "price"
            Element priceElement = product.selectFirst("span.price");
            String productPrice = priceElement != null ? priceElement.text() : "Price not available";

            // Print the extracted product name and price
            System.out.println("Product: " + productName + " | Price: " + productPrice);

            // Add the product to the database object
            obj.additem(productName, productPrice, "shuk");
        }

        // Print the list of products added to the database
        obj.printArray();
    }




}

