package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the capped policy breach metric steps in order and keeps a trace of each. */
public final class CappedPolicyBreachMetricEngine {
    private final List<CappedPolicyBreachMetricAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public CappedPolicyBreachMetricEngine(
            List<CappedPolicyBreachMetricAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<CappedPolicyBreachMetricAdjuster> getSteps() {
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

    public double evaluate(CappedPolicyBreachMetric item) {
        double current = item.weightedTotal();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            CappedPolicyBreachMetricAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<CappedPolicyBreachMetric> items) {
        Map<String, Double> results = new HashMap<>();
        for (CappedPolicyBreachMetric item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
