package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the scheduled bank statement agreement steps in order and keeps a trace of each. */
public final class ScheduledBankStatementAgreementEngine {
    private final List<ScheduledBankStatementAgreementModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public ScheduledBankStatementAgreementEngine(
            List<ScheduledBankStatementAgreementModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<ScheduledBankStatementAgreementModifier> getSteps() {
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

    public double evaluate(ScheduledBankStatementAgreement item) {
        double current = item.netValue();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            ScheduledBankStatementAgreementModifier step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<ScheduledBankStatementAgreement> items) {
        Map<String, Double> results = new HashMap<>();
        for (ScheduledBankStatementAgreement item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
