package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the strict reconciliation window steps in order and keeps a trace of each. */
public final class StrictReconciliationWindowEngine {
    private final List<StrictReconciliationWindowAdjuster> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public StrictReconciliationWindowEngine(
            List<StrictReconciliationWindowAdjuster> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<StrictReconciliationWindowAdjuster> getSteps() {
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

    public double price(StrictReconciliationWindow item) {
        double current = item.adjustedTotal();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            StrictReconciliationWindowAdjuster step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<StrictReconciliationWindow> items) {
        Map<String, Double> results = new HashMap<>();
        for (StrictReconciliationWindow item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
