package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the filing target steps in order and keeps a trace of each. */
public final class FilingTargetEngine {
    private final List<FilingTargetStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public FilingTargetEngine(List<FilingTargetStep> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<FilingTargetStep> getSteps() {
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

    public double compute(FilingTarget item) {
        double current = item.weightedLoad();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            FilingTargetStep step = steps.get(index);
            double before = current;
            current = step.adjust(item, current);
            if (before != current) {
                trace.add(String.format("%s. %s changed %s to %s", index + 1, step.describe(), before, current));
            }
        }
        if (current < floor) {
            return floor;
        }
        if (current > ceiling) {
            return ceiling;
        }
        return current;
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<FilingTarget> items) {
        Map<String, Double> results = new HashMap<>();
        for (FilingTarget item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
