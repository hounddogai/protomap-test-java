package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the seasonal accrual assignment steps in order and keeps a trace of each. */
public final class SeasonalAccrualAssignmentEngine {
    private final List<SeasonalAccrualAssignmentModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public SeasonalAccrualAssignmentEngine(
            List<SeasonalAccrualAssignmentModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<SeasonalAccrualAssignmentModifier> getSteps() {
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

    public double price(SeasonalAccrualAssignment item) {
        double current = item.projectedLoad();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            SeasonalAccrualAssignmentModifier step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<SeasonalAccrualAssignment> items) {
        Map<String, Double> results = new HashMap<>();
        for (SeasonalAccrualAssignment item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
