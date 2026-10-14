package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary distribution target steps in order and keeps a trace of each. */
public final class PrimaryDistributionTargetEngine {
    private final List<PrimaryDistributionTargetStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryDistributionTargetEngine(
            List<PrimaryDistributionTargetStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryDistributionTargetStep> getSteps() {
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

    public double run(PrimaryDistributionTarget item) {
        double current = item.adjustedValue();
        this.trace = new ArrayList<>();
        for (PrimaryDistributionTargetStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PrimaryDistributionTarget> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryDistributionTarget item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
