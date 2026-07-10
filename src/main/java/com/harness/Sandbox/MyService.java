package com.harness.Sandbox;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MyService {

    public List<String> processData(List<String> input) {
        return input.stream()
                .map(String::toUpperCase)
                .map(s -> s + "-processed")
                .collect(Collectors.toList());
    }
}
