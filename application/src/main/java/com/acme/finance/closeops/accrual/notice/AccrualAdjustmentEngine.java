package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the accrual adjustment steps in order and keeps a trace of each. */
public final class AccrualAdjustmentEngine {
    private final List<AccrualAdjustmentModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public AccrualAdjustmentEngine(
            List<AccrualAdjustmentModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<AccrualAdjustmentModifier> getSteps() {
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

    public double evaluate(AccrualAdjustment item) {
        double current = item.adjustedValue();
        this.trace = new ArrayList<>();
        for (AccrualAdjustmentModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<AccrualAdjustment> items) {
        Map<String, Double> results = new HashMap<>();
        for (AccrualAdjustment item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
