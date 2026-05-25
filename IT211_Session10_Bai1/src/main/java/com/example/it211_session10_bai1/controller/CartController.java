package com.example.it211_session10_bai1.controller;

import com.example.it211_session10_bai1.dto.CartItemRequest;
import com.example.it211_session10_bai1.entity.CartItem;
import com.example.it211_session10_bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {
    private final CartService cartService;
    @PostMapping("/add")
    public Object addToCart(
            @Valid @RequestBody CartItemRequest request,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(error -> {
                errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                );
            });
            log.warn("Request thêm giỏ hàng không hợp lệ: {}", errors);
            return errors;
        }
        return cartService.addToCart(request);
    }
    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {
        return cartService.getCartByUserId(userId);
    }
}