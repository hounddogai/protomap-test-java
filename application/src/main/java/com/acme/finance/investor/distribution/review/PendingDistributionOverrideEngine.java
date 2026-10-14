package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the pending distribution override steps in order and keeps a trace of each. */
public final class PendingDistributionOverrideEngine {
    private final List<PendingDistributionOverrideStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PendingDistributionOverrideEngine(
            List<PendingDistributionOverrideStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PendingDistributionOverrideStep> getSteps() {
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

    public double compute(PendingDistributionOverride item) {
        double current = item.adjustedLoad();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            PendingDistributionOverrideStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<PendingDistributionOverride> items) {
        Map<String, Double> results = new HashMap<>();
        for (PendingDistributionOverride item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
