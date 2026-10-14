package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the pending rating metric steps in order and keeps a trace of each. */
public final class PendingRatingMetricEngine {
    private final List<PendingRatingMetricStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PendingRatingMetricEngine(
            List<PendingRatingMetricStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PendingRatingMetricStep> getSteps() {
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

    public double price(PendingRatingMetric item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (PendingRatingMetricStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PendingRatingMetric> items) {
        Map<String, Double> results = new HashMap<>();
        for (PendingRatingMetric item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
