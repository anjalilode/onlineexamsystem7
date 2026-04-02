package com.exam.onlineexamsystem7.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.exam.onlineexamsystem7.model.Result;
import com.exam.onlineexamsystem7.service.ResultService;

@RestController
@CrossOrigin
@RequestMapping("/api/results")
public class ResultController {

    @Autowired
    private ResultService resultService;

    @PostMapping("/save")
    public Result save(@RequestBody Result result) {
        return resultService.saveResult(result);
    }
}