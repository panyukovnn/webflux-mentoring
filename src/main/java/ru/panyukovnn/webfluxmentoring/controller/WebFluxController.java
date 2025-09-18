package ru.panyukovnn.webfluxmentoring.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.panyukovnn.webfluxmentoring.service.StubService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class WebFluxController {

    private final StubService stubService;

    @GetMapping("/demo")
    public Mono<String> getDemo() {
        return stubService.composeParallelCalls();
    }

    @GetMapping(
        value = "/demo-sse",
        produces = MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<String> getDemoSse() {
        return stubService.handleFluxParallelCalls();
    }
}
