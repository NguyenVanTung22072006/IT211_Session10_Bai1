package com.example.it211_session10_bai1.service;

import com.example.it211_session10_bai1.dto.CartItemRequest;
import com.example.it211_session10_bai1.entity.CartItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class CartService {
    private final List<CartItem> cartItems = new ArrayList<>();
    private Long currentId = 1L;
    public CartItem addToCart(CartItemRequest request) {
        log.info(
                "Nhận request thêm giỏ hàng userId: {}, productId: {}, quantity: {}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );
        for (CartItem item : cartItems) {
            if (item.getUserId().equals(request.getUserId())
                    && item.getProductId().equals(request.getProductId())) {
                item.setQuantity(
                        item.getQuantity() + request.getQuantity()
                );
                log.info(
                        "Cộng dồn sản phẩm thành công productId: {}, quantity mới: {}",
                        item.getProductId(),
                        item.getQuantity()
                );
                return item;
            }
        }
        CartItem newItem = new CartItem(
                currentId++,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );
        cartItems.add(newItem);
        log.info(
                "Thêm sản phẩm mới vào giỏ thành công productId: {}",
                newItem.getProductId()
        );
        return newItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Lấy danh sách giỏ hàng của userId: {}", userId);
        List<CartItem> result = new ArrayList<>();
        for (CartItem item : cartItems) {
            if (item.getUserId().equals(userId)) {
                result.add(item);
            }
        }
        return result;
    }
}