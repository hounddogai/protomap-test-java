package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the legacy amortization budget steps in order and keeps a trace of each. */
public final class LegacyAmortizationBudgetEngine {
    private final List<LegacyAmortizationBudgetFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public LegacyAmortizationBudgetEngine(
            List<LegacyAmortizationBudgetFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<LegacyAmortizationBudgetFactor> getSteps() {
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

    public double evaluate(LegacyAmortizationBudget item) {
        double current = item.effectiveVolume();
        this.trace = new ArrayList<>();
        for (LegacyAmortizationBudgetFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<LegacyAmortizationBudget> items) {
        Map<String, Double> results = new HashMap<>();
        for (LegacyAmortizationBudget item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
