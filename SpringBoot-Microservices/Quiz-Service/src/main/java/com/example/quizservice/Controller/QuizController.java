package com.example.quizservice.Controller;


import com.example.quizservice.DTO.QuestionDTO;
import com.example.quizservice.DTO.QuizDTO;
import com.example.quizservice.DTO.ResponseDTO;
import com.example.quizservice.Model.Quiz;
import com.example.quizservice.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("Generatequiz")
    public ResponseEntity<String> generatequiz(@RequestBody QuizDTO quizdto){
        return quizService.generatequiz(quizdto.getTitle(), quizdto.getNoofquestions(), quizdto.getCategory());
    }

    @GetMapping("getquiz/{id}")
    public ResponseEntity<List<QuestionDTO>> getquiz(@PathVariable int id){
        return quizService.getquiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submit(@PathVariable int id,  @RequestBody List<ResponseDTO> responses){
        return quizService.submitquiz(id, responses);
    }

}
