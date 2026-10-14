package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the distribution schedule steps in order and keeps a trace of each. */
public final class DistributionScheduleEngine {
    private final List<DistributionScheduleAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public DistributionScheduleEngine(
            List<DistributionScheduleAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<DistributionScheduleAdjuster> getSteps() {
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

    public double evaluate(DistributionSchedule item) {
        double current = item.projectedExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            DistributionScheduleAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<DistributionSchedule> items) {
        Map<String, Double> results = new HashMap<>();
        for (DistributionSchedule item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
