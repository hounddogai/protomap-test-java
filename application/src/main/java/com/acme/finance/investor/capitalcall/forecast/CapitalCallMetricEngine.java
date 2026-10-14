package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the capital call metric steps in order and keeps a trace of each. */
public final class CapitalCallMetricEngine {
    private final List<CapitalCallMetricModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public CapitalCallMetricEngine(
            List<CapitalCallMetricModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<CapitalCallMetricModifier> getSteps() {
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

    public double price(CapitalCallMetric item) {
        double current = item.netExposure();
        this.trace = new ArrayList<>();
        for (CapitalCallMetricModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<CapitalCallMetric> items) {
        Map<String, Double> results = new HashMap<>();
        for (CapitalCallMetric item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
