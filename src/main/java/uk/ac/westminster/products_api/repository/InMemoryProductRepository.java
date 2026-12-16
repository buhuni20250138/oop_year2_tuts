
package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.PhysicalProduct;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> products = new HashMap<>();

    public InMemoryProductRepository() {
        products.put(1L, new PhysicalProduct(
                1L, "Mug", 8.50, 0.3, "10 x 8 x 8 cm"));

        products.put(2L, new PhysicalProduct(
                2L, "Laptop", 1200.00, 2.0, "35 x 25 x 2 cm"));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public Product save(Product product) {
        products.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        products.remove(id);
    }
}
