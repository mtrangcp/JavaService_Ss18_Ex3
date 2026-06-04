package com.btvn.ss18ex3.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    private List<CartItemDto> items;
}