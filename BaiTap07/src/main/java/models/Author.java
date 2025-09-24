package models;
import jakarta.persistence.*;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import java.time.LocalDate;
import java.sql.Date;
@Entity
@Table(name = "Author")
@JacksonXmlRootElement(localName = "Author")
public class Author {
    @Id
    @Column(name = "Author_Id")
    private Integer authorId;

    @Column(name = "Author_Name")
    private String authorName;

    @Column(name = "Date_Of_Birth")
    private LocalDate dateOfBirth;

    // getters & setters
    public Integer getAuthorId() { return authorId; }
    public void setAuthorId(Integer authorId) { this.authorId = authorId; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
}