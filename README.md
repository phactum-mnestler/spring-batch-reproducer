# Spring Batch Reproducer for Async Task Executor

This repository shows the optimistic locking failure when using Spring Batch 6.0.1 with a `ThreadPoolTaskExecutor`.

Files of interest:
* Job configuration `src/main/kotlin/com/example/reproducer/DummyJobConfiguration.kt`
* Race condition test `src/test/kotlin/com/example/reproducer/DummyJobTest.kt`
