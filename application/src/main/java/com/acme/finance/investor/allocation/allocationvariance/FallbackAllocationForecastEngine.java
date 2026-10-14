package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the fallback allocation forecast steps in order and keeps a trace of each. */
public final class FallbackAllocationForecastEngine {
    private final List<FallbackAllocationForecastFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public FallbackAllocationForecastEngine(
            List<FallbackAllocationForecastFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<FallbackAllocationForecastFactor> getSteps() {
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

    public double evaluate(FallbackAllocationForecast item) {
        double current = item.netVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            FallbackAllocationForecastFactor step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<FallbackAllocationForecast> items) {
        Map<String, Double> results = new HashMap<>();
        for (FallbackAllocationForecast item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
