package com.arhaangirdhar.jobqueue.worker.service;

public interface JobProcessorService {
    void processJob(String jobId);
}
