package com.thc.firstproject.dto;

import com.thc.firstproject.entity.Coffee;
import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class CoffeeForm {
    private Long id;
    private String name;
    private String price;

    public Coffee toEntity() {return new Coffee(id, name, price);}
}
