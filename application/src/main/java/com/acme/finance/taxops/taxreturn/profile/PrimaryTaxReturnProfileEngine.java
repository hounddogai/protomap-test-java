package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary tax return profile steps in order and keeps a trace of each. */
public final class PrimaryTaxReturnProfileEngine {
    private final List<PrimaryTaxReturnProfileFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryTaxReturnProfileEngine(
            List<PrimaryTaxReturnProfileFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryTaxReturnProfileFactor> getSteps() {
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

    public double run(PrimaryTaxReturnProfile item) {
        double current = item.effectiveLoad();
        this.trace = new ArrayList<>();
        for (PrimaryTaxReturnProfileFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PrimaryTaxReturnProfile> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryTaxReturnProfile item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
