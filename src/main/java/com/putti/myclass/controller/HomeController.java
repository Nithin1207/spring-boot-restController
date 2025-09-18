package com.putti.myclass.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import com.putti.myclass.model.JobPost;
import com.putti.myclass.service.JobService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class HomeController {

    @Autowired
    private JobService service;

    @GetMapping("/jobPosts")
    public List<JobPost> getAllJobs() {
        return service.getAllJobs();
    }

    @GetMapping("/jobPost/{postId}")
    public JobPost getJob(@PathVariable int postId) {
        return service.getJob(postId);
    }

    @PostMapping("/jobPost")
    public void addJob(@RequestBody JobPost jobPost) {
        service.addJob(jobPost);

    }

    @PutMapping("/jobPost")
    public void updateJob(@RequestBody JobPost jobPost) {
        service.updateJob(jobPost);

    }

    @DeleteMapping("/jobPost/{postId}")
    public void deleteJob(@PathVariable int postId) {
        service.deleteJob(postId);

    }
}
