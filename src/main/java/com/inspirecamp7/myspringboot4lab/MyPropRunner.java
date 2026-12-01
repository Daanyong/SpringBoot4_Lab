package com.inspirecamp7.myspringboot4lab;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class MyPropRunner implements CommandLineRunner {

    private final MyPropProperties myPropProperties;

    @Value("${myprop.username}")
    private String valueUsername;

    @Value("${myprop.port}")
    private int valuePort;

    @Override
    public void run(String... args) {
        log.debug("[@Value] username={}, port={}", valueUsername, valuePort);
        log.info("[@ConfigurationProperties] username={}, port={}",
                myPropProperties.getUsername(), myPropProperties.getPort());
    }
}