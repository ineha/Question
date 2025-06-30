package com.question.service;

import com.question.repositories.QuestionRepository;
import com.question.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService{

    @Autowired
    QuestionRepository questionRepository;

    @Override
    public Question createQuiz(Question question) {
        questionRepository.save(question);
        return question;
    }

    @Override
    public List<Question> getAllQuiz() {
       return questionRepository.findAll();
    }

    @Override
    public Question getQuizById(int id) throws Exception {
        return questionRepository.findById((long) id).orElseThrow(()-> new Exception("Id not found"));
    }

    @Override
    public List<Question> findQuestionByquizId(long quizId) {
        return questionRepository.findByQuizId(quizId);
    }
}
