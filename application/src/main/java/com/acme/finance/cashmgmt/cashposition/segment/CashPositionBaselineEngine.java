package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the cash position baseline steps in order and keeps a trace of each. */
public final class CashPositionBaselineEngine {
    private final List<CashPositionBaselineFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public CashPositionBaselineEngine(
            List<CashPositionBaselineFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<CashPositionBaselineFactor> getSteps() {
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

    public double compute(CashPositionBaseline item) {
        double current = item.weightedVolume();
        this.trace = new ArrayList<>();
        for (CashPositionBaselineFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<CashPositionBaseline> items) {
        Map<String, Double> results = new HashMap<>();
        for (CashPositionBaseline item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
