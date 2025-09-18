package com.putti.myclass.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import com.putti.myclass.model.JobPost;
import com.putti.myclass.repo.JobPostRepo;

@Service
public class JobService {
    @Autowired
    private JobPostRepo repo;

    public List<JobPost> getAllJobs() {
        return repo.getAllJobs();
    }

    public JobPost getJob(int PostId) {
        return repo.getJob(PostId);

    }

    public void addJob(JobPost job) {
        repo.addJob(job);
    }

    public JobPost updateJob(JobPost jobPost) {
        return repo.updateJob(jobPost);

    }

    public void deleteJob(int postId) {
        repo.deleteJob(postId);

    }
}
