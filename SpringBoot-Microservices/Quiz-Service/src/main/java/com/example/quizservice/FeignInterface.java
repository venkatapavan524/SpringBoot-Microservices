package com.example.quizservice;

import com.example.quizservice.DTO.QuestionDTO;
import com.example.quizservice.DTO.ResponseDTO;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "QUESTION-SERVICE")
public interface FeignInterface {


    @GetMapping("questions/generate")
    public ResponseEntity<List<Integer>> generate(@RequestParam String category, @RequestParam int noofquestions);

    @PostMapping("questions/getquestions")
    public ResponseEntity<List<QuestionDTO>> getquestions(@RequestBody List<Integer> ids);

    @PostMapping("questions/result")
    public ResponseEntity<Integer> result(@RequestBody List<ResponseDTO> responses);


}
