package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the pool reservation steps in order and keeps a trace of each. */
public final class PoolReservationEngine {
    private final List<PoolReservationFactor> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public PoolReservationEngine(List<PoolReservationFactor> steps, List<String> trace, double floor, double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<PoolReservationFactor> getSteps() {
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

    public double price(PoolReservation item) {
        double current = item.effectiveTotal();
        this.trace = new ArrayList<>();
        for (PoolReservationFactor step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<PoolReservation> items) {
        Map<String, Double> results = new HashMap<>();
        for (PoolReservation item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
