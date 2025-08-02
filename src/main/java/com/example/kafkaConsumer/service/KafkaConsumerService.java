package main.java.com.example.kafkaConsumer.service;

import com.example.kafkaConsumer.dto.OrderData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

//    @KafkaListener(topics = "kafka_demo_topic_1", groupId = "kafkaGroup1")
//    public void receiveKafkaMessage(String receivedMsg) {
//        System.out.println("Kafka message received. Message : " + receivedMsg);
////        return receivedMsg;
//    }

    @KafkaListener(topics = "kafka_demo_topic_2", groupId = "kafkaGroup1")
    public void receiveJsonKafkaMessage(OrderData orderData) {
        System.out.println("Kafka message received. Message : " + orderData.toString());
//        return receivedMsg;
    }


}
