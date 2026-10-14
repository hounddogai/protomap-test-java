package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the adaptive distribution checkpoint steps in order and keeps a trace of each. */
public final class AdaptiveDistributionCheckpointEngine {
    private final List<AdaptiveDistributionCheckpointStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public AdaptiveDistributionCheckpointEngine(
            List<AdaptiveDistributionCheckpointStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<AdaptiveDistributionCheckpointStep> getSteps() {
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

    public double run(AdaptiveDistributionCheckpoint item) {
        double current = item.weightedLoad();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            AdaptiveDistributionCheckpointStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<AdaptiveDistributionCheckpoint> items) {
        Map<String, Double> results = new HashMap<>();
        for (AdaptiveDistributionCheckpoint item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
