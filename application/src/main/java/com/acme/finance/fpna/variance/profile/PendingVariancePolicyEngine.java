package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the pending variance policy steps in order and keeps a trace of each. */
public final class PendingVariancePolicyEngine {
    private final List<PendingVariancePolicyFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PendingVariancePolicyEngine(
            List<PendingVariancePolicyFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PendingVariancePolicyFactor> getSteps() {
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

    public double price(PendingVariancePolicy item) {
        double current = item.weightedValue();
        this.trace = new ArrayList<>();
        for (PendingVariancePolicyFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PendingVariancePolicy> items) {
        Map<String, Double> results = new HashMap<>();
        for (PendingVariancePolicy item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
