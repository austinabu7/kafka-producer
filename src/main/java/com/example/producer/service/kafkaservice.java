package com.example.producer.service;


import com.example.producer.model.kafkamodel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class kafkaservice {


    @Autowired
    private KafkaTemplate<String, kafkamodel> Kafkatemplate;

    public String sendMessage(kafkamodel course)
    {
        Kafkatemplate.send("austin","course",course);
        return "course added in kafka";
    }


}
