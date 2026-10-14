package com.acme.finance.spendctl.policybreach.adjustment;

public record CapCappedPolicyBreachMetricAdjuster(double cap) implements CappedPolicyBreachMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedPolicyBreachMetric item, double value) {
        return Math.min(value, cap);
    }
}
