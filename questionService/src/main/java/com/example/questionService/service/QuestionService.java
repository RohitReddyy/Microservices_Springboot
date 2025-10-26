package com.example.questionService.service;


import com.example.questionService.model.Question;
import com.example.questionService.model.QuestionWrapper;
import com.example.questionService.model.Response;
import com.example.questionService.repo.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepo questionRepo;

    public List<Question> showAllQuestions() {
        return questionRepo.findAll();
    }

    public Question createQuestion(Question question) {
        return questionRepo.save(question);
    }

    public List<Question> showByCategory(String topic) {
        return questionRepo.findByCategoryIgnoreCase(topic);
    }

    public Question updateQuestion(Question question) {
        return questionRepo.save(question);
    }

    public Optional<Question> getQuestionById(int id) {
        return questionRepo.findById(id);
    }

    public String deleteQuestion(int id) {
        questionRepo.deleteById(id);
        return "Deleted Question with id: " + id;
    }

    public List<Integer> generateQuestionsForQuiz(String category, Integer numQ) {
        List<Integer> questionIndexes = questionRepo.findRandomByCategory(category, numQ);
        return questionIndexes;

    }

    public List<QuestionWrapper> getQuestionFromQuestionIds(List<Integer> questionIds) {
        List<Question> questions = new ArrayList<>();
        List<QuestionWrapper> questionWrappers = new ArrayList<>();

        for(Integer id : questionIds) {
            Question q =  questionRepo.findById(id).get();
            questions.add(q);
        }

        for (Question q : questions) {
            QuestionWrapper questionWrapper = new QuestionWrapper(
                    q.getId(),
                    q.getQuestion(),
                    q.getOption1(),
                    q.getOption2(),
                    q.getOption3(),
                    q.getOption4()
            );
            questionWrappers.add(questionWrapper);
        }

        return questionWrappers;
    }

    public Integer calculateScore(List<Response> responses) {
        int score = 0;

        for (Response r : responses) {
            Question q = questionRepo.findById(r.getId()).get();
            if(r.getResponse().equals(q.getCorrectAnswer())) {
                score++;
            }
        }
        return score;
    }
}
