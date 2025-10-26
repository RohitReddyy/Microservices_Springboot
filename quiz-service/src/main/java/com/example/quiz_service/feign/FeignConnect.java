package com.example.quiz_service.feign;

import com.example.quiz_service.model.QuestionWrapper;
import com.example.quiz_service.model.Response;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTIONSERVICE")
public interface FeignConnect {
    @GetMapping("question/createquiz")
    public List<Integer> createQuiz(@RequestParam String category, @RequestParam Integer numQ);

    @PostMapping("question/getQuestionsForQuiz")
    public List<QuestionWrapper> getQuestionsForQuiz(@RequestBody List<Integer> questionIds);

    @PostMapping("question/getScore")
    public Integer getScore(@RequestBody List<Response> responses) ;
}
