package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary vendor spend budget steps in order and keeps a trace of each. */
public final class PrimaryVendorSpendBudgetEngine {
    private final List<PrimaryVendorSpendBudgetModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryVendorSpendBudgetEngine(
            List<PrimaryVendorSpendBudgetModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryVendorSpendBudgetModifier> getSteps() {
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

    public double evaluate(PrimaryVendorSpendBudget item) {
        double current = item.effectiveExposure();
        this.trace = new ArrayList<>();
        for (PrimaryVendorSpendBudgetModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PrimaryVendorSpendBudget> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryVendorSpendBudget item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
