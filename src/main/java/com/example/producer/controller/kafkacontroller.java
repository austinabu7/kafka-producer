package com.example.producer.controller;


import com.example.producer.model.kafkamodel;
import com.example.producer.service.kafkaservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka")
public class kafkacontroller {


    @Autowired
    private kafkaservice service;


   @PostMapping("/addCourse")
   public ResponseEntity<String> sendMessage(@RequestBody kafkamodel course)
   {
     String response = service.sendMessage(course);
     return new ResponseEntity<String>(response,HttpStatus.OK);

   }


}
