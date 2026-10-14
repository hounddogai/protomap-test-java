package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary elimination cycle steps in order and keeps a trace of each. */
public final class PrimaryEliminationCycleEngine {
    private final List<PrimaryEliminationCycleStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryEliminationCycleEngine(
            List<PrimaryEliminationCycleStep> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryEliminationCycleStep> getSteps() {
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

    public double run(PrimaryEliminationCycle item) {
        double current = item.projectedExposure();
        this.trace = new ArrayList<>();
        for (int index = 0; index < steps.size(); index++) {
            PrimaryEliminationCycleStep step = steps.get(index);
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

    public Map<String, Double> evaluateAll(List<PrimaryEliminationCycle> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryEliminationCycle item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
