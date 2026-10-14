package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the template override steps in order and keeps a trace of each. */
public final class TemplateOverrideEngine {
    private final List<TemplateOverrideStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public TemplateOverrideEngine(List<TemplateOverrideStep> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<TemplateOverrideStep> getSteps() {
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

    public double compute(TemplateOverride item) {
        double current = item.adjustedLoad();
        this.trace = new ArrayList<>();
        for (TemplateOverrideStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<TemplateOverride> items) {
        Map<String, Double> results = new HashMap<>();
        for (TemplateOverride item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
