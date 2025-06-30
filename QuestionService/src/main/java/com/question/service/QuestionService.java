package com.question.service;

import com.question.entity.Question;

import java.util.List;

public interface QuestionService {
    Question createQuiz(Question quiz);
    List<Question> getAllQuiz();
    Question getQuizById(int id) throws Exception;
    List<Question> findQuestionByquizId(long quizId);
}
