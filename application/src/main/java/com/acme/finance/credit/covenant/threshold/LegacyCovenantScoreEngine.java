package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the legacy covenant score steps in order and keeps a trace of each. */
public final class LegacyCovenantScoreEngine {
    private final List<LegacyCovenantScoreAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public LegacyCovenantScoreEngine(
            List<LegacyCovenantScoreAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<LegacyCovenantScoreAdjuster> getSteps() {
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

    public double compute(LegacyCovenantScore item) {
        double current = item.projectedExposure();
        this.trace = new ArrayList<>();
        for (LegacyCovenantScoreAdjuster step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<LegacyCovenantScore> items) {
        Map<String, Double> results = new HashMap<>();
        for (LegacyCovenantScore item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
