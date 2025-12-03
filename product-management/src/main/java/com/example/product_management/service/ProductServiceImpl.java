package com.example.product_management.service;

import com.example.product_management.entity.Product;
import com.example.product_management.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Sort;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    private final ProductRepository productRepository;
    
    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    //sort list
    public List<Product> getAllProducts(Sort sort) {
        return productRepository.findAll(sort);
    }


    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    @Override
    public Product saveProduct(Product product) {
        // Validation logic can go here
        return productRepository.save(product);
    }
    
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
   
    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> getProductsByCategory(String category,Sort sort) {
        
        return productRepository.findByCategoryOrderByPriceAsc(category);
    }

    @Override
    public List<Product> searchProductsAdvanced(String name, String category, 
                                                java.math.BigDecimal minPrice, 
                                                java.math.BigDecimal maxPrice) {
        return productRepository.searchProducts(name, category, minPrice, maxPrice);
    }

    @Override
    public List<Product> searchProductsAdvanced(String name, String category, 
                                                java.math.BigDecimal minPrice, 
                                                java.math.BigDecimal maxPrice,
                                                Sort sort) {
        // Note: Sorting with custom queries may require additional handling
        return productRepository.searchProducts(name, category, minPrice, maxPrice);
    }

    @Override
    public List<String> getAllCategories() {
        return productRepository.findAllCategories();
    }

    @Override
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.findByNameContaining(keyword, pageable);
    }


//statistic methods

    @Override
    public long countProductsByCategory(String category) {
        return productRepository.countByCategory(category);
    }

    @Override
    public java.math.BigDecimal calculateTotalInventoryValue() {
        return productRepository.calculateTotalValue();
    }

    @Override
    public java.math.BigDecimal caculateAveragePrice() {
        return productRepository.calculateAveragePrice();
    }

    @Override
    public List<Product> getLowStockProducts(int threshold) {
        return productRepository.findLowStockProducts(threshold);
    }

    @Override
    public long getTotalProduct() {
        return productRepository.countAllProducts();
    }

    @Override
    public List<Product> getRecentProductsByDate(int limit) {
        return productRepository.findTop5ByOrderByIdDesc();
    }

    @Override
    public Map<String, Long> getCategoryStatistics() {
        List<String> categories = productRepository.findAllCategories();
        Map<String, Long> stats = new HashMap<>();
        
        for (String category : categories) {
            long count = productRepository.countByCategory(category);
            stats.put(category, count);
        }
        
        return stats;
    }

    @Override
    public Map<String, Object> getDashboardData() {
        Map<String, Object> dashboardData = new HashMap<>();
        
        dashboardData.put("totalProducts", productRepository.count());
        dashboardData.put("totalValue", calculateTotalInventoryValue());
        dashboardData.put("averagePrice", caculateAveragePrice());
        dashboardData.put("categoryStats", getCategoryStatistics());
        dashboardData.put("lowStockProducts", getLowStockProducts(10));
        dashboardData.put("recentProducts", getRecentProductsByDate(5));
        
        return dashboardData;
    }
}