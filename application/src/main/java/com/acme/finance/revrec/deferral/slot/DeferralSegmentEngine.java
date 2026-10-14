package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the deferral segment steps in order and keeps a trace of each. */
public final class DeferralSegmentEngine {
    private final List<DeferralSegmentFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public DeferralSegmentEngine(List<DeferralSegmentFactor> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<DeferralSegmentFactor> getSteps() {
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

    public double run(DeferralSegment item) {
        double current = item.adjustedValue();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            DeferralSegmentFactor step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<DeferralSegment> items) {
        Map<String, Double> results = new HashMap<>();
        for (DeferralSegment item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
