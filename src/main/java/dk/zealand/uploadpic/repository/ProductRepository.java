package dk.zealand.uploadpic.repository;
import dk.zealand.uploadpic.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Product product) {
        String sql = "insert into product(name, image_path) values (?, ?)";
        jdbcTemplate.update(sql, product.getName(), product.getImagePath());
    }
}