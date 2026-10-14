package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the withholding score steps in order and keeps a trace of each. */
public final class WithholdingScoreEngine {
    private final List<WithholdingScoreStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public WithholdingScoreEngine(List<WithholdingScoreStep> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<WithholdingScoreStep> getSteps() {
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

    public double compute(WithholdingScore item) {
        double current = item.effectiveValue();
        this.trace = new ArrayList<>();
        for (WithholdingScoreStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<WithholdingScore> items) {
        Map<String, Double> results = new HashMap<>();
        for (WithholdingScore item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
