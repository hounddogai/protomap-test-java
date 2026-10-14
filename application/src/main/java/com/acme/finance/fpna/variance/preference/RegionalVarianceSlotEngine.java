package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the regional variance slot steps in order and keeps a trace of each. */
public final class RegionalVarianceSlotEngine {
    private final List<RegionalVarianceSlotModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public RegionalVarianceSlotEngine(
            List<RegionalVarianceSlotModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<RegionalVarianceSlotModifier> getSteps() {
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

    public double compute(RegionalVarianceSlot item) {
        double current = item.effectiveValue();
        this.trace = new ArrayList<>();
        for (RegionalVarianceSlotModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<RegionalVarianceSlot> items) {
        Map<String, Double> results = new HashMap<>();
        for (RegionalVarianceSlot item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
