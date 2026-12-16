package uk.ac.westminster.products_api.service;
import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
        private final ProductRepository productRepository;

        public ProductService(ProductRepository productRepository) {
            this.productRepository = productRepository;
        }

        public List<Product> getAllProducts() {
            return productRepository.findAll();
        }

        public Product findById(Long id) {
            return productRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Product not found"));
        }

        public Product addProduct(Product product) {
            return productRepository.save(product);
        }

        public void deleteProduct(Long id) {
            productRepository.delete(id);
        }
    public List<String> getAllSummaries() {
        return productRepository.findAll()
                .stream()
                .map(Product::getSummary)
                .toList();
    }
    public List<Product> findByName(String name) {
        return productRepository.findAll()
                .stream()
                .filter(p -> p.getName().toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();
    }
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    }