package ru.panyukovnn.webfluxmentoring.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.Random;

/**
 * Это должен быть реактивный feign клиент, который отп
 */
@Service
@RequiredArgsConstructor
public class StubClient {

    private final WebClient webClient;

    public Mono<String> callDelayStub() {
        return webClient.get()
            .uri("http://localhost:7007/mock")
            .retrieve()
            .bodyToMono(String.class);
    }

    public Mono<String> callDelayStubWithAdditionalRandomDelay() {
        return webClient.get()
            .uri("http://localhost:7007/mock")
            .retrieve()
            .bodyToMono(String.class)
            .publishOn(Schedulers.boundedElastic())
            .map(it -> {
                try {
                    Thread.sleep(new Random().nextInt(5000));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                return it;
            });
    }

}
