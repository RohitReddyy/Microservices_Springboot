package com.example.quiz_service.service;


import com.example.quiz_service.feign.FeignConnect;
import com.example.quiz_service.model.Question;
import com.example.quiz_service.model.QuestionWrapper;
import com.example.quiz_service.model.Quiz;
import com.example.quiz_service.model.Response;
import com.example.quiz_service.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuizRepo quizRepo;

//    @Autowired
//    private QuestionRepo questionRepo;

    @Autowired
    private FeignConnect feignConnect;

    public String createQuiz(String category, int numQ, String title) {
        List<Integer> questionIds = feignConnect.createQuiz(category,numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionIds);
        quizRepo.save(quiz);
        return "saved";
    }

    public List<QuestionWrapper> getQuizById(int id) {
        Quiz quiz = quizRepo.findById(id).get();
        List<Integer>  questionIds = quiz.getQuestionIds();
        return feignConnect.getQuestionsForQuiz(questionIds);
    }

    public Integer calculateScore(Integer id, List<Response> responseList) {
        return feignConnect.getScore(responseList);
    }

}
