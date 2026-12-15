package com.example.deliverybooks.persistence.unidirectional.many_to_many;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToMany;
import java.util.List;


@Entity(name = "uni_authors_many_to_many")
@Table(name = "uni_authors_many_to_many")
public class author {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private long id;
@ManyToMany
@JoinTable(
        name = "uni_books_authors",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "author_id")
)
private List<author> authors;
}
