package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary provision segment steps in order and keeps a trace of each. */
public final class PrimaryProvisionSegmentEngine {
    private final List<PrimaryProvisionSegmentAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryProvisionSegmentEngine(
            List<PrimaryProvisionSegmentAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryProvisionSegmentAdjuster> getSteps() {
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

    public double price(PrimaryProvisionSegment item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (PrimaryProvisionSegmentAdjuster step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PrimaryProvisionSegment> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryProvisionSegment item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
