package com.example.reproducer

import org.awaitility.kotlin.atMost
import org.awaitility.kotlin.await
import org.awaitility.kotlin.until
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.RepeatedTest
import org.springframework.batch.core.job.Job
import org.springframework.batch.core.job.JobExecution
import org.springframework.batch.core.job.parameters.JobParametersBuilder
import org.springframework.batch.core.launch.JobOperator
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.batch.autoconfigure.BatchTaskExecutor
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.core.task.TaskExecutor
import java.time.Duration

@SpringBootTest
class DummyJobTest {
    @Autowired
    lateinit var jobOperator: JobOperator

    @Autowired
    lateinit var dummyJob: Job

    @Autowired
    @BatchTaskExecutor
    lateinit var batchTaskExecutor: TaskExecutor

    @RepeatedTest(100)
    fun triggerJob() {
        val params = JobParametersBuilder().addLong("timestamp", System.currentTimeMillis()).toJobParameters()

        val execution = jobOperator.start(dummyJob, params)

        execution.waitForResult()
        assertEquals("COMPLETED", execution.exitStatus.exitCode)
    }

    private fun JobExecution.waitForResult() {
        await atMost Duration.ofSeconds(10) until { exitStatus.exitCode != "UNKNOWN" }
    }
}