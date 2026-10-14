package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the bank statement preference steps in order and keeps a trace of each. */
public final class BankStatementPreferenceEngine {
    private final List<BankStatementPreferenceStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public BankStatementPreferenceEngine(
            List<BankStatementPreferenceStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<BankStatementPreferenceStep> getSteps() {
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

    public double compute(BankStatementPreference item) {
        double current = item.effectiveValue();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            BankStatementPreferenceStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<BankStatementPreference> items) {
        Map<String, Double> results = new HashMap<>();
        for (BankStatementPreference item : items) {
            results.put(item.getCode(), compute(item));
        }
        return results;
    }
}
