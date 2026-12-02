package com.example.quizservice.Service;


import com.example.quizservice.DTO.QuestionDTO;
import com.example.quizservice.DTO.ResponseDTO;
import com.example.quizservice.FeignInterface;
import com.example.quizservice.Model.Quiz;
import com.example.quizservice.Repository.QuizRepo;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    FeignInterface feignInterface;


    public ResponseEntity<String> generatequiz(String title, int noofquestions, String category) {

        List<Integer> questionids = feignInterface.generate(category, noofquestions).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionids(questionids);
        quizRepo.save(quiz);
        return new ResponseEntity<>("Success", HttpStatus.OK);


    }

    public ResponseEntity<List<QuestionDTO>> getquiz(int id) {
        Optional<Quiz> quiz = quizRepo.findById(id);
        List<Integer> questions = quiz.get().getQuestionids();

        return feignInterface.getquestions(questions);
    }

    public ResponseEntity<Integer> submitquiz(int id, List<ResponseDTO> responses) {
        return feignInterface.result(responses);
    }

}
