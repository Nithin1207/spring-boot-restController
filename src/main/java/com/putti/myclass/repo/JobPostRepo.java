package com.putti.myclass.repo;

import com.putti.myclass.model.JobPost;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class JobPostRepo {

    private List<JobPost> jobs = new ArrayList<>(Arrays.asList(
            new JobPost(10, "javaDeveloper", "15+ years of experience", 12,
                    List.of("java", "hibernates", "html", "jsp")),
            new JobPost(20, "pythonDeveloper", "10+ years of experience", 10,
                    List.of("python", "django", "html", "flask"))));

    public List<JobPost> getAllJobs() {
        return jobs;
    }

    public JobPost getJob(int PostId) {
        for (JobPost job : jobs) {
            if (job.getPostId() == PostId) {
                return job;
            }

        }
        return null;
    }

    public void addJob(JobPost job) {
        jobs.add(job);
    }

    public JobPost updateJob(JobPost jobPost) {

        for (JobPost jobpost : jobs) {
            if (jobpost.getPostId() == jobPost.getPostId()) {

                jobpost.setPostProfile(jobPost.getPostProfile());
                jobpost.setPostDesc(jobPost.getPostDesc());
                jobpost.setReqExperience(jobPost.getReqExperience());
                jobpost.setPostTechStack(jobPost.getPostTechStack());

            }

        }
        return null;

    }

    public void deleteJob(int postId) {
        for (JobPost jobpost : jobs) {
            if (jobpost.getPostId() == postId) {
                jobs.remove(jobpost);
            }

        }

    }
}
