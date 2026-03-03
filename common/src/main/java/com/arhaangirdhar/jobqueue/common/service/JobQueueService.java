package com.arhaangirdhar.jobqueue.common.service;

import com.arhaangirdhar.jobqueue.common.entity.JobEntity;

import java.util.List;

public interface JobQueueService {
    void enqueueJob(JobEntity job);

    String dequeueJob();

    void moveToDeadLetterQueue(String jobId);

    List<String> dequeueDeadLetterJobs();
}
