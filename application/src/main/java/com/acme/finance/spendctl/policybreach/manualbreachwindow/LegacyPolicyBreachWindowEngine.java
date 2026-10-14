package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the legacy policy breach window steps in order and keeps a trace of each. */
public final class LegacyPolicyBreachWindowEngine {
    private final List<LegacyPolicyBreachWindowAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public LegacyPolicyBreachWindowEngine(
            List<LegacyPolicyBreachWindowAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<LegacyPolicyBreachWindowAdjuster> getSteps() {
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

    public double price(LegacyPolicyBreachWindow item) {
        double current = item.adjustedVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            LegacyPolicyBreachWindowAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<LegacyPolicyBreachWindow> items) {
        Map<String, Double> results = new HashMap<>();
        for (LegacyPolicyBreachWindow item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
