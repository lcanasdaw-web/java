package com.example.deliverybooks;

import com.example.deliverybooks.domain.book.Author;
import com.example.deliverybooks.domain.book.Book;
import com.example.deliverybooks.domain.book.Publisher;
import com.example.deliverybooks.domain.client.Client;
import com.example.deliverybooks.domain.shared.valueobjects.Email;
import com.example.deliverybooks.domain.shared.valueobjects.Phone;
import com.example.deliverybooks.domain.shared.valueobjects.Isbn;
import com.example.deliverybooks.domain.shared.valueobjects.Money;
import com.example.deliverybooks.domain.shared.valueobjects.Weight;
import com.example.deliverybooks.domain.shared.valueobjects.WeightUnit;

import java.math.BigDecimal;
import java.util.Currency;

public class App {
    public static void main(String[] args) {

        Author author = Author.of("J.R.R. Tolkien");
        Publisher publisher = Publisher.of("Minotauro");

        Book book = Book.of(
            "El Señor de los Anillos",
            Isbn.of("9788445000663"),
            Money.of(new BigDecimal("29.99"), Currency.getInstance("EUR")),
            Weight.of(new BigDecimal("0.850"), WeightUnit.KILOGRAM),
            publisher,
            author
        );

        Client client = Client.of(
            "Carlos García",
            Email.of("carlos@example.com"),
            Phone.of("+34612345678")
        );

        System.out.println("=== DELIVERYBOOKS ===");
        System.out.println("Cliente: " + client.getName());
        System.out.println("Libro: " + book.getTitle());
        System.out.println("Autor: " + author.getName());
        System.out.println("Editorial: " + publisher.getName());
    }
}