package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the sweep checkpoint steps in order and keeps a trace of each. */
public final class SweepCheckpointEngine {
    private final List<SweepCheckpointFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public SweepCheckpointEngine(List<SweepCheckpointFactor> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<SweepCheckpointFactor> getSteps() {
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

    public double compute(SweepCheckpoint item) {
        double current = item.effectiveVolume();
        this.trace = new ArrayList<>();
        for (SweepCheckpointFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<SweepCheckpoint> items) {
        Map<String, Double> results = new HashMap<>();
        for (SweepCheckpoint item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
