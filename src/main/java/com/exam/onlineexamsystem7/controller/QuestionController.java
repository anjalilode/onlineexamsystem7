package com.exam.onlineexamsystem7.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.exam.onlineexamsystem7.model.Question;
import com.exam.onlineexamsystem7.service.QuestionService;

@RestController
@CrossOrigin
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping("/add")
    public Question addQuestion(@RequestBody Question q) {
        return questionService.addQuestion(q);
    }

    @GetMapping("/all")
    public List<Question> getAll() {
        return questionService.getAllQuestions();
    }
}