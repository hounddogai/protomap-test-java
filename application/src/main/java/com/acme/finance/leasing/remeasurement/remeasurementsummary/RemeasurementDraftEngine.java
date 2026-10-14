package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the remeasurement draft steps in order and keeps a trace of each. */
public final class RemeasurementDraftEngine {
    private final List<RemeasurementDraftFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public RemeasurementDraftEngine(
            List<RemeasurementDraftFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<RemeasurementDraftFactor> getSteps() {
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

    public double compute(RemeasurementDraft item) {
        double current = item.effectiveVolume();
        this.trace = new ArrayList<>();
        for (RemeasurementDraftFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<RemeasurementDraft> items) {
        Map<String, Double> results = new HashMap<>();
        for (RemeasurementDraft item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
