package com.arhaangirdhar.jobqueue.common.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories("com.arhaangirdhar.jobqueue.common.repository")
@EntityScan("com.arhaangirdhar.jobqueue.common.entity")
@EnableJpaAuditing
public class JpaConfig {
}
