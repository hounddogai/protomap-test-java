package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the driver claim steps in order and keeps a trace of each. */
public final class DriverClaimEngine {
    private final List<DriverClaimAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public DriverClaimEngine(List<DriverClaimAdjuster> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<DriverClaimAdjuster> getSteps() {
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

    public double price(DriverClaim item) {
        double current = item.adjustedVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            DriverClaimAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<DriverClaim> items) {
        Map<String, Double> results = new HashMap<>();
        for (DriverClaim item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
