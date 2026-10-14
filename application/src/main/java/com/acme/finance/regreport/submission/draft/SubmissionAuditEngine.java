package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the submission audit steps in order and keeps a trace of each. */
public final class SubmissionAuditEngine {
    private final List<SubmissionAuditFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public SubmissionAuditEngine(List<SubmissionAuditFactor> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<SubmissionAuditFactor> getSteps() {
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

    public double run(SubmissionAudit item) {
        double current = item.effectiveVolume();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            SubmissionAuditFactor step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<SubmissionAudit> items) {
        Map<String, Double> results = new HashMap<>();
        for (SubmissionAudit item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
