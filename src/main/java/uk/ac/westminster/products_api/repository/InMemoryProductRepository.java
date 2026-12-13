package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.Product;

import java.util.List;
import java.util.Map;
import java.util.ArrayList

@Repository
public class InMemoryProductRepository {
}
private final Map<Long, Product> store = new HashMap<>();
private Long nextId =1L;
public InMemoryProductRepository() {
// TODO: create your seed products here and save() each one
    save (new Product(45,"Mug",75.5) );

}
@Override
public Product save(Product product) {
if(product.getId()== null){
    product.setId(nextId);
    nextId++;


}
@Override
public List<Product> findAll() {
  return new ArrayList<>(store.values());
}
@Override
public Optional<Product> findById(Long id) {
  return Optional.ofNullable(store.get(id));
}
@Override
public void delete(Long id) {
    store.remove(id);
}

