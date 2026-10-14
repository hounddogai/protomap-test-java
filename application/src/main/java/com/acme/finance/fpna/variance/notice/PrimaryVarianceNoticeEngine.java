package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the primary variance notice steps in order and keeps a trace of each. */
public final class PrimaryVarianceNoticeEngine {
    private final List<PrimaryVarianceNoticeFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PrimaryVarianceNoticeEngine(
            List<PrimaryVarianceNoticeFactor> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PrimaryVarianceNoticeFactor> getSteps() {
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

    public double evaluate(PrimaryVarianceNotice item) {
        double current = item.effectiveTotal();
        this.trace = new ArrayList<>();
        for (PrimaryVarianceNoticeFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PrimaryVarianceNotice> items) {
        Map<String, Double> results = new HashMap<>();
        for (PrimaryVarianceNotice item : items) {
            results.put(item.getCode(), evaluate(item));
        }
        return results;
    }
}
