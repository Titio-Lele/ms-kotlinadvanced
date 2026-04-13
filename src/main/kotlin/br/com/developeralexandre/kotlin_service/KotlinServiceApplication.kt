package br.com.developeralexandre.kotlin_service

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KotlinServiceApplication

fun main(args: Array<String>) {
	runApplication<KotlinServiceApplication>(*args)
}
