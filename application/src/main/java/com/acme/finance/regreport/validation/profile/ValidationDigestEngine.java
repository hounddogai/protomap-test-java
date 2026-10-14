package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the validation digest steps in order and keeps a trace of each. */
public final class ValidationDigestEngine {
    private final List<ValidationDigestAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public ValidationDigestEngine(
            List<ValidationDigestAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<ValidationDigestAdjuster> getSteps() {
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

    public double price(ValidationDigest item) {
        double current = item.projectedVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            ValidationDigestAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<ValidationDigest> items) {
        Map<String, Double> results = new HashMap<>();
        for (ValidationDigest item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
