package br.com.developeralexandre.kotlin_service.controller

import io.micrometer.core.instrument.Counter
import io.micrometer.core.instrument.MeterRegistry
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController(
    meterRegistry: MeterRegistry
) {

    private val helloCounter: Counter = Counter.builder("hello_requests_total")
        .description("Total de chamadas ao endpoint hello")
        .register(meterRegistry)

    @GetMapping("/hello")
    fun hello(): Map<String, String> {
        helloCounter.increment()

        return mapOf(
            "message" to "Olá meu amigo de aventuras!",
            "service" to "kotlin-service"
        )
    }
}