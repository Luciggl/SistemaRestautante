package com.luciggl.dev.SistemaRestaurante.services;

import com.luciggl.dev.SistemaRestaurante.entities.OrderItemEntity;
import com.luciggl.dev.SistemaRestaurante.repositories.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

public class OrderItemService {
    @Autowired
    private OrderItemRepository itemRepository;

    public List<OrderItemEntity> getOrderItens(){
        return itemRepository.findAll();
    }

    public Optional<OrderItemEntity> getOrderItemById(Long id){
        return Optional.of(itemRepository.getReferenceById(id));
    }

    public HttpStatus createOrderItens(OrderItemEntity itemEntity){
        try {
            itemRepository.save(itemEntity);
            return HttpStatus.ACCEPTED;
        } catch (Error e){
            throw new RuntimeException("Item Nao criado");
        }
    }
}
