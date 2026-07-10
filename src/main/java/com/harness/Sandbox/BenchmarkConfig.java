package com.harness.Sandbox;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class BenchmarkConfig {

    private static ConfigurableApplicationContext context;

    public static ConfigurableApplicationContext getContext() {

        if (context == null) {
            context = SpringApplication.run(DemoApplication.class);
        }

        return context;
    }
}