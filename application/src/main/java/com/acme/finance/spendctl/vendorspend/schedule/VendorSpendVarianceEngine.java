package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.numbers.Numbers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs the vendor spend variance steps in order and keeps a trace of each. */
public final class VendorSpendVarianceEngine {
    private final List<VendorSpendVarianceModifier> steps;
    private List<String> trace;
    private final double floor;
    private final double ceiling;

    public VendorSpendVarianceEngine(
            List<VendorSpendVarianceModifier> steps,
            List<String> trace,
            double floor,
            double ceiling) {
        this.steps = steps;
        this.trace = trace;
        this.floor = floor;
        this.ceiling = ceiling;
    }

    public List<VendorSpendVarianceModifier> getSteps() {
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

    public double price(VendorSpendVariance item) {
        double current = item.effectiveValue();
        this.trace = new ArrayList<>();
        for (VendorSpendVarianceModifier step : steps) {
            double next = step.adjust(item, current);
            trace.add(String.format("%s: %s -> %s", step.describe(), Math.round(current * 100.0) / 100.0, Math.round(next * 100.0) / 100.0));
            current = next;
        }
        return Numbers.clampFloat(current, floor, ceiling);
    }

    public String explain() {
        return String.join("\n", trace);
    }

    public Map<String, Double> evaluateAll(List<VendorSpendVariance> items) {
        Map<String, Double> results = new HashMap<>();
        for (VendorSpendVariance item : items) {
            results.put(item.getCode(), price(item));
        }
        return results;
    }
}
