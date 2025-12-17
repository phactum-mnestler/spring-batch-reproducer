package com.example.reproducer

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class SpringBatchReproducerApplication

fun main(args: Array<String>) {
	runApplication<SpringBatchReproducerApplication>(*args)
}
