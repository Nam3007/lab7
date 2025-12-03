package com.example.product_management.service;

import com.example.product_management.entity.Product;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public interface ProductService {
    
    List<Product> getAllProducts();

    //sort list
    List<Product> getAllProducts(Sort sort);
    
    Optional<Product> getProductById(Long id);
    
    Product saveProduct(Product product);
    
    void deleteProduct(Long id);
    
    
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByCategory(String category,Sort sort);


    List<Product> searchProductsAdvanced(String name, String category, 
                                         java.math.BigDecimal minPrice, 
                                         java.math.BigDecimal maxPrice);

    List<Product> searchProductsAdvanced(String name, String category, 
                                         java.math.BigDecimal minPrice, 
                                         java.math.BigDecimal maxPrice,
                                         Sort sort);

    List<String> getAllCategories();

    Page<Product> searchProducts(String keyword, Pageable pageable);


    // Statistics methods
    long countProductsByCategory(String category);
    java.math.BigDecimal calculateTotalInventoryValue();
    java.math.BigDecimal caculateAveragePrice();
    List<Product> getLowStockProducts(int threshold);
    long getTotalProduct();
    
    List<Product> getRecentProductsByDate(int limit);
    java.util.Map<String, Long> getCategoryStatistics();
    java.util.Map<String, Object> getDashboardData();

}
