package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the collateral slot steps in order and keeps a trace of each. */
public final class CollateralSlotEngine {
    private final List<CollateralSlotAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public CollateralSlotEngine(List<CollateralSlotAdjuster> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<CollateralSlotAdjuster> getSteps() {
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

    public double compute(CollateralSlot item) {
        double current = item.netVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            CollateralSlotAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<CollateralSlot> items) {
        Map<String, Double> results = new HashMap<>();
        for (CollateralSlot item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
