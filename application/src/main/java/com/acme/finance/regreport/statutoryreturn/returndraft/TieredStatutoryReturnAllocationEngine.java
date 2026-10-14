package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the tiered statutory return allocation steps in order and keeps a trace of each. */
public final class TieredStatutoryReturnAllocationEngine {
    private final List<TieredStatutoryReturnAllocationStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public TieredStatutoryReturnAllocationEngine(
            List<TieredStatutoryReturnAllocationStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<TieredStatutoryReturnAllocationStep> getSteps() {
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

    public double price(TieredStatutoryReturnAllocation item) {
        double current = item.effectiveTotal();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            TieredStatutoryReturnAllocationStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<TieredStatutoryReturnAllocation> items) {
        Map<String, Double> results = new HashMap<>();
        for (TieredStatutoryReturnAllocation item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
