package com.example.reproducer

import org.springframework.batch.core.job.Job
import org.springframework.batch.core.job.builder.JobBuilder
import org.springframework.batch.core.repository.JobRepository
import org.springframework.batch.core.step.Step
import org.springframework.batch.core.step.builder.StepBuilder
import org.springframework.batch.infrastructure.repeat.RepeatStatus
import org.springframework.boot.batch.autoconfigure.BatchTaskExecutor
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor

@Configuration
class DummyJobConfiguration {
    @Bean
    fun dummyJob(jobRepository: JobRepository, dummyStep: Step): Job {
        return JobBuilder("dummy-job", jobRepository).start(dummyStep).build()
    }

    @Bean
    fun dummyStep(jobRepository: JobRepository): Step {
        return StepBuilder("dummy-step", jobRepository)
            .tasklet { _, _ -> println("Do stuff") ; RepeatStatus.FINISHED }
            .build()
    }

    @Bean
    @BatchTaskExecutor
    fun batchTaskExecutor() = ThreadPoolTaskExecutor().apply {
        maxPoolSize = 1
        afterPropertiesSet()
    }
}