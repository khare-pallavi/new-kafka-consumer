package main.java.com.example.kafkaConsumer.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderData {
    private String orderId;
    private String orderAmt;
    private String customerName;
    private List<String> itemList;

}
