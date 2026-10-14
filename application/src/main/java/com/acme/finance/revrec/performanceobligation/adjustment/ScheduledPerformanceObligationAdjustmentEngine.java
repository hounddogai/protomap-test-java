package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the scheduled performance obligation adjustment steps in order and keeps a trace of each. */
public final class ScheduledPerformanceObligationAdjustmentEngine {
    private final List<ScheduledPerformanceObligationAdjustmentStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public ScheduledPerformanceObligationAdjustmentEngine(
            List<ScheduledPerformanceObligationAdjustmentStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<ScheduledPerformanceObligationAdjustmentStep> getSteps() {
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

    public double run(ScheduledPerformanceObligationAdjustment item) {
        double current = item.effectiveExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            ScheduledPerformanceObligationAdjustmentStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<ScheduledPerformanceObligationAdjustment> items) {
        Map<String, Double> results = new HashMap<>();
        for (ScheduledPerformanceObligationAdjustment item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
