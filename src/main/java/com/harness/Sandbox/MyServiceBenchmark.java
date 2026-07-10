package com.harness.Sandbox;

import org.openjdk.jmh.annotations.*;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;

@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class MyServiceBenchmark {

    private MyService service;

    private List<String> input;

    @Setup(Level.Trial)
    public void setup() {

        service = BenchmarkConfig
                .getContext()
                .getBean(MyService.class);

        input = IntStream.range(0, 10_000)
                .mapToObj(i -> "record-" + i)
                .toList();
    }

    @Benchmark
    public List<String> benchmarkProcessData() {
        return service.processData(input);
    }
}
