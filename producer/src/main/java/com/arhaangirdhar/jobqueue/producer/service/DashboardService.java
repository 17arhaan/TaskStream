package com.arhaangirdhar.jobqueue.producer.service;

import com.arhaangirdhar.jobqueue.producer.dto.CommonResponse;

public interface DashboardService {
    CommonResponse getJobsSummary();

    CommonResponse getSystemMetrics();
}
