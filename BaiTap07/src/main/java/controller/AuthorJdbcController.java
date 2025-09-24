package controller;
import connection.DBConnection;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ui.Model;
import models.Author;
import java.sql.Date;
import java.sql.*;
import java.util.*;

@Controller
public class AuthorJdbcController {

    @GetMapping("/authors/xml-jdbc")
    public ResponseEntity<byte[]> exportXmlJdbc() throws Exception {
        List<Map<String, Object>> authors = new ArrayList<>();

        try (Connection conn = new DBConnection().getConnection();
        	     Statement stmt = conn.createStatement();
        	     ResultSet rs = stmt.executeQuery("SELECT Author_Id, Author_Name, Date_Of_Birth FROM Author")) {

        	    while (rs.next()) {
        	        Map<String, Object> row = new LinkedHashMap<>();
        	        row.put("AuthorId", rs.getInt("Author_Id"));
        	        row.put("AuthorName", rs.getString("Author_Name"));
        	        row.put("DateOfBirth", rs.getDate("Date_Of_Birth"));
        	        authors.add(row);
        	    }
        	}


        // Chuyển list -> XML
        XmlMapper xmlMapper = new XmlMapper();
        String xmlContent = xmlMapper.writeValueAsString(authors);

        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=authors.xml")
                .header("Content-Type", "application/xml")
                .body(xmlContent.getBytes());
    }
    @GetMapping("/authors")
    public String listAuthors(Model model) {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT Author_Id, Author_Name, Date_Of_Birth FROM Author";

        try (Connection conn = new DBConnection().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Integer id = rs.getInt("Author_Id");
                String name = rs.getString("Author_Name");
                java.sql.Date dob = rs.getDate("Date_Of_Birth");  // dùng java.sql.Date
                authors.add(new Author());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        model.addAttribute("authors", authors);
        return "authors";  // render authors.html
    }

}