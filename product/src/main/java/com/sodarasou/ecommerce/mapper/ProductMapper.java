package com.sodarasou.ecommerce.mapper;

import com.sodarasou.ecommerce.dto.request.ProductRequest;
import com.sodarasou.ecommerce.dto.response.ProductPurchaseResponse;
import com.sodarasou.ecommerce.dto.response.ProductResponse;
import com.sodarasou.ecommerce.entity.Category;
import com.sodarasou.ecommerce.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductMapper {
    public Product toProduct(ProductRequest request) {
         if (request == null) {
             return null;
         }
         return Product.builder()
                 .name(request.name())
                 .description(request.description())
                 .availableQuantity(request.availableQuantity())
                 .price(request.price())
                 .category(
                         Category.builder()
                                 .id(request.categoryId())
                                 .build()
                 )
                 .build();
    }

    public ProductResponse toProductResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getAvailableQuantity(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCategory().getName(),
                product.getCategory().getDescription()
        );
    }

    public ProductPurchaseResponse toProductPurchaseResponse(Product product, double quantity) {
        return new ProductPurchaseResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                quantity
        );
    }
}
