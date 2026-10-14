package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the filing variance steps in order and keeps a trace of each. */
public final class FilingVarianceEngine {
    private final List<FilingVarianceAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public FilingVarianceEngine(List<FilingVarianceAdjuster> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<FilingVarianceAdjuster> getSteps() {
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

    public double evaluate(FilingVariance item) {
        double current = item.netExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            FilingVarianceAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<FilingVariance> items) {
        Map<String, Double> results = new HashMap<>();
        for (FilingVariance item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
