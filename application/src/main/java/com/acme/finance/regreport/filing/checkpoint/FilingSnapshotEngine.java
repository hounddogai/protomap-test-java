package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the filing snapshot steps in order and keeps a trace of each. */
public final class FilingSnapshotEngine {
    private final List<FilingSnapshotStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public FilingSnapshotEngine(List<FilingSnapshotStep> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<FilingSnapshotStep> getSteps() {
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

    public double evaluate(FilingSnapshot item) {
        double current = item.weightedExposure();
        this.trace = new ArrayList<>();
        for (FilingSnapshotStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<FilingSnapshot> items) {
        Map<String, Double> results = new HashMap<>();
        for (FilingSnapshot item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
