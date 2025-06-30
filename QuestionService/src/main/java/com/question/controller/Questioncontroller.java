package com.question.controller;

import com.question.service.QuestionService;
import com.question.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class Questioncontroller {

    @Autowired
    QuestionService questionService;

    @PostMapping("/saveQuestion")
    public void saveQuiz(@RequestBody Question quizEntity) {
        questionService.createQuiz(quizEntity);
    }
    @GetMapping("/getQuestionById")
    public void getquiz(@RequestParam int quizId) throws Exception {
        questionService.getQuizById(quizId);
    }
    @GetMapping("/getAllQuestion")
    public List<Question> getAll() {
        return questionService.getAllQuiz();
    }
    @GetMapping("/quiz/{quizId}")
    public List<Question> getQuestionbyQuizId(@PathVariable long quizId) {
        return questionService.findQuestionByquizId(quizId);
    }
}
