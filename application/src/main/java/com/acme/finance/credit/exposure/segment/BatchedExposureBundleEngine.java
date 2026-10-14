package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the batched exposure bundle steps in order and keeps a trace of each. */
public final class BatchedExposureBundleEngine {
    private final List<BatchedExposureBundleAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public BatchedExposureBundleEngine(
            List<BatchedExposureBundleAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<BatchedExposureBundleAdjuster> getSteps() {
        return steps;
    }

    public List<String> getTrace() {
        return trace;
    }

    public void setTrace(List<String> trace) {
        this.trace = trace;
    }

    public double getFloor() {
        return floor;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double price(BatchedExposureBundle item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (BatchedExposureBundleAdjuster step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<BatchedExposureBundle> items) {
        Map<String, Double> results = new HashMap<>();
        for (BatchedExposureBundle item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
