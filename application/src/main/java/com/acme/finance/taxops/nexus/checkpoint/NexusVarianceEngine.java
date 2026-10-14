package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the nexus variance steps in order and keeps a trace of each. */
public final class NexusVarianceEngine {
    private final List<NexusVarianceModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public NexusVarianceEngine(List<NexusVarianceModifier> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<NexusVarianceModifier> getSteps() {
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

    public double price(NexusVariance item) {
        double current = item.measuredValue();
        this.trace = new ArrayList<>();
        for (NexusVarianceModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<NexusVariance> items) {
        Map<String, Double> results = new HashMap<>();
        for (NexusVariance item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
