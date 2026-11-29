package com.example.order_producer.Controllers;

import com.example.order_producer.Services.OrderProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/create-order")
    public String createOrder(@RequestBody String message){

        orderProducer.sendOrder(message);

        return "Order CReated SUcessfully ..";

    }

    @PostMapping("/bulk/{ordercount}")
    public String createBulkOrder(@PathVariable int ordercount){

        if(ordercount<1 || ordercount >10000){
            throw new IllegalArgumentException("Invalid Order-Count");
        }

        for(int i=0;i<=ordercount;i++){
            orderProducer.sendOrder("Order - "+i);
        }
        return ordercount+" publish calls Completed";
    }

}
