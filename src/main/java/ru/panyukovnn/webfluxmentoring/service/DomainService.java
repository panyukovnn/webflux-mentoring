package ru.panyukovnn.webfluxmentoring.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Slf4j
@Repository
public class DomainService {

    public Mono<String> save(String entity) {
        return Mono.fromRunnable(() -> {
                log.info("Выполняю сохранение");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            })
            .thenReturn(entity)
            //.subscribeOn(Schedulers.boundedElastic())
            ;
    }
}
