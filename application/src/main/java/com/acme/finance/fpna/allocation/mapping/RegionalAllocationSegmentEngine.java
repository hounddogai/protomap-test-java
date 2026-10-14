package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the regional allocation segment steps in order and keeps a trace of each. */
public final class RegionalAllocationSegmentEngine {
    private final List<RegionalAllocationSegmentModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public RegionalAllocationSegmentEngine(
            List<RegionalAllocationSegmentModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<RegionalAllocationSegmentModifier> getSteps() {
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

    public double compute(RegionalAllocationSegment item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (RegionalAllocationSegmentModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<RegionalAllocationSegment> items) {
        Map<String, Double> results = new HashMap<>();
        for (RegionalAllocationSegment item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
