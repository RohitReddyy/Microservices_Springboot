package com.example.questionService.controller;


import com.example.questionService.model.Question;
import com.example.questionService.model.QuestionWrapper;
import com.example.questionService.model.Response;
import com.example.questionService.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/getall")
    public ResponseEntity<List<Question>> showAllQuestions() {
        try {
            return new ResponseEntity<>(questionService.showAllQuestions(), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    };

    @PostMapping("/add")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        try {
            return new ResponseEntity<>(questionService.createQuestion(question), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/category/{topic}")
    public ResponseEntity<List<Question>> showAllQuestionsByTopic(@PathVariable("topic") String topic) {
        try{
            return new ResponseEntity<>(questionService.showByCategory(topic), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<Optional<Question>> showQuestionById(@PathVariable("id") int id) {
        try {
            return new ResponseEntity<>(questionService.getQuestionById(id), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/update")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question) {
        try {
            return new ResponseEntity<>(questionService.updateQuestion(question), HttpStatus.OK);
        }
        catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable("id") int id) {
        try {
            return new ResponseEntity<>(questionService.deleteQuestion(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("createquiz")
    public ResponseEntity<List<Integer>> createQuiz(@RequestParam String category, @RequestParam Integer numQ) {
        try{
            return new ResponseEntity<>(questionService.generateQuestionsForQuiz(category, numQ), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("getQuestionsForQuiz")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsForQuiz(@RequestBody List<Integer> questionIds) {
        try {
            return new ResponseEntity<>(questionService.getQuestionFromQuestionIds(questionIds), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        try{
            return new ResponseEntity<>(questionService.calculateScore(responses), HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
