package com.example.demo.EntityClass;
import java.math.BigDecimal;
import java.util.List;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class ProductClass {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(nullable = false)
	private String name;
	@Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal price;
	@ManyToOne
	 @JoinColumn(name = "category_id", nullable = false)
	private Category category;
	
	 @ElementCollection
	 @CollectionTable(name = "product_attributes", joinColumns = @JoinColumn(name = "product_id"))
	private List<ProductAttributes> attributes;

}
