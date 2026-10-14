package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the deferral schedule steps in order and keeps a trace of each. */
public final class DeferralScheduleEngine {
    private final List<DeferralScheduleStep> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public DeferralScheduleEngine(List<DeferralScheduleStep> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<DeferralScheduleStep> getSteps() {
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

    public double run(DeferralSchedule item) {
        double current = item.netValue();
        this.trace = new ArrayList<>();
        for (DeferralScheduleStep step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<DeferralSchedule> items) {
        Map<String, Double> results = new HashMap<>();
        for (DeferralSchedule item : items) {
            results.put(item.getCode(), run(item));
        }
        return results;
    }
}
