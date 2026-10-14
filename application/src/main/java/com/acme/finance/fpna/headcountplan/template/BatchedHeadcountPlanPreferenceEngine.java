package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the batched headcount plan preference steps in order and keeps a trace of each. */
public final class BatchedHeadcountPlanPreferenceEngine {
    private final List<BatchedHeadcountPlanPreferenceFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public BatchedHeadcountPlanPreferenceEngine(
            List<BatchedHeadcountPlanPreferenceFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<BatchedHeadcountPlanPreferenceFactor> getSteps() {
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

    public double run(BatchedHeadcountPlanPreference item) {
        double current = item.projectedTotal();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            BatchedHeadcountPlanPreferenceFactor step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<BatchedHeadcountPlanPreference> items) {
        Map<String, Double> results = new HashMap<>();
        for (BatchedHeadcountPlanPreference item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
