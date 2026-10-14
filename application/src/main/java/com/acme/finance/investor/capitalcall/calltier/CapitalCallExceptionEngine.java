package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the capital call exception steps in order and keeps a trace of each. */
public final class CapitalCallExceptionEngine {
    private final List<CapitalCallExceptionStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public CapitalCallExceptionEngine(
            List<CapitalCallExceptionStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<CapitalCallExceptionStep> getSteps() {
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

    public double price(CapitalCallException item) {
        double current = item.netVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            CapitalCallExceptionStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<CapitalCallException> items) {
        Map<String, Double> results = new HashMap<>();
        for (CapitalCallException item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
