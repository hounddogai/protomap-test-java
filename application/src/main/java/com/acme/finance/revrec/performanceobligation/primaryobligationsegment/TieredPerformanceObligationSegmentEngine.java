package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the tiered performance obligation segment steps in order and keeps a trace of each. */
public final class TieredPerformanceObligationSegmentEngine {
    private final List<TieredPerformanceObligationSegmentFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public TieredPerformanceObligationSegmentEngine(
            List<TieredPerformanceObligationSegmentFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<TieredPerformanceObligationSegmentFactor> getSteps() {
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

    public double evaluate(TieredPerformanceObligationSegment item) {
        double current = item.projectedValue();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            TieredPerformanceObligationSegmentFactor step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<TieredPerformanceObligationSegment> items) {
        Map<String, Double> results = new HashMap<>();
        for (TieredPerformanceObligationSegment item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
