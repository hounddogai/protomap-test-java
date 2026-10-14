package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the batched statutory return claim steps in order and keeps a trace of each. */
public final class BatchedStatutoryReturnClaimEngine {
    private final List<BatchedStatutoryReturnClaimAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public BatchedStatutoryReturnClaimEngine(
            List<BatchedStatutoryReturnClaimAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<BatchedStatutoryReturnClaimAdjuster> getSteps() {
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

    public double run(BatchedStatutoryReturnClaim item) {
        double current = item.weightedExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            BatchedStatutoryReturnClaimAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<BatchedStatutoryReturnClaim> items) {
        Map<String, Double> results = new HashMap<>();
        for (BatchedStatutoryReturnClaim item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
