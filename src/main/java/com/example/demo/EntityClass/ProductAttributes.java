package com.example.demo.EntityClass;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ProductAttributes {
	private String attribute_name;
    private String attribute_value;

}
