package ru.panyukovnn.webfluxmentoring.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.panyukovnn.webfluxmentoring.client.StubClient;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class StubService {

    private final StubClient stubClient;
    private final DomainService domainService;

    public Mono<String> composeParallelCalls() {
        return Mono.zip(responses -> {
                    return Arrays.stream(responses)
                        .map(it -> (String) it)
                        .collect(Collectors.joining());
                },

                stubClient.callDelayStub(),
                stubClient.callDelayStub(),
                stubClient.callDelayStub(),
                stubClient.callDelayStub(),
                stubClient.callDelayStub()
            )
            // Если раскомментировать данный участок кода и не переключать поток, то при нагрузке будет заметна явная деградация
//            .flatMap(combinedResponse -> {
//                return domainService.save(combinedResponse);
//            })
            .timeout(Duration.ofSeconds(5))
            ;
    }

    public Flux<String> handleFluxParallelCalls() {
        List<Mono<String>> monos = Stream.generate(stubClient::callDelayStubWithAdditionalRandomDelay)
            .limit(10)
            .toList();

        return Flux.merge(monos)
            .doOnNext(it -> log.info(it));
    }
}
